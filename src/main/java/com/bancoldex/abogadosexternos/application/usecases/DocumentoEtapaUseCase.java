package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.DocumentoEtapaDTO;
import com.bancoldex.abogadosexternos.domain.entities.DocumentoEtapa;
import com.bancoldex.abogadosexternos.domain.entities.EtapaCaso;
import com.bancoldex.abogadosexternos.domain.entities.Caso;
import com.bancoldex.abogadosexternos.domain.repositories.DocumentoEtapaRepository;
import com.bancoldex.abogadosexternos.domain.repositories.EtapaCasoRepository;
import com.bancoldex.abogadosexternos.domain.repositories.CasoRepository;
import com.bancoldex.abogadosexternos.infrastructure.services.S3Service;
import com.bancoldex.abogadosexternos.infrastructure.services.S3PathService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.security.MessageDigest;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Caso de uso para gestión de documentos de etapa.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional
public class DocumentoEtapaUseCase {

    @Autowired
    private DocumentoEtapaRepository documentoRepository;
    
    @Autowired
    private EtapaCasoRepository etapaCasoRepository;
    
    @Autowired
    private CasoRepository casoRepository;
    
    @Autowired
    private S3Service s3Service;
    
    @Autowired
    private S3PathService s3PathService;

    public DocumentoEtapaDTO subirDocumento(String idEtapaCaso, MultipartFile archivo, String descripcion, String usuario) {
        try {
            // Validar que la etapa existe
            EtapaCaso etapaCaso = etapaCasoRepository.findById(idEtapaCaso)
                    .orElseThrow(() -> new RuntimeException("Etapa de caso no encontrada"));
            
            // Obtener información del caso para construir la ruta S3
            Caso caso = casoRepository.findById(etapaCaso.getIdCaso())
                    .orElseThrow(() -> new RuntimeException("Caso no encontrado"));
            
            // Generar ID único para el documento
            String idDocumento = UUID.randomUUID().toString();
            
            // Extraer tipo de documento desde la extensión del archivo
            String tipoDocumento = extraerExtension(archivo.getOriginalFilename());
            
            // Construir ruta S3 usando el servicio especializado
            String rutaS3 = s3PathService.buildS3Path(idEtapaCaso, archivo.getOriginalFilename());
            
            // Calcular hash del archivo
            String hashArchivo = calcularHash(archivo.getBytes());
            
            // Subir archivo a S3
            String urlS3 = s3Service.subirArchivo(rutaS3, archivo);
            
            // Crear entidad documento
            DocumentoEtapa documento = new DocumentoEtapa(idDocumento, idEtapaCaso, archivo.getOriginalFilename(), usuario);
            documento.setEtapaCaso(etapaCaso);
            documento.setTipoDocumento(tipoDocumento);
            documento.setUrlS3(urlS3);
            documento.setTamanioArchivo(archivo.getSize());
            documento.setHashArchivo(hashArchivo);
            
            // Guardar en base de datos
            documento = documentoRepository.save(documento);
            
            return mapToDTO(documento);
            
        } catch (Exception e) {
            throw new RuntimeException("Error al subir documento: " + e.getMessage(), e);
        }
    }

    @Transactional(readOnly = true)
    public List<DocumentoEtapaDTO> getDocumentosByEtapa(String idEtapaCaso) {
        return documentoRepository.findByIdEtapaCasoAndActivo(idEtapaCaso, "S")
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public DocumentoEtapaDTO getDocumentoById(String idDocumento) {
        DocumentoEtapa documento = documentoRepository.findById(idDocumento)
                .orElseThrow(() -> new RuntimeException("Documento no encontrado"));
        return mapToDTO(documento);
    }

    public Resource descargarDocumento(String idDocumento) {
        DocumentoEtapa documento = documentoRepository.findById(idDocumento)
                .orElseThrow(() -> new RuntimeException("Documento no encontrado"));
        
        return s3Service.descargarArchivo(documento.getUrlS3());
    }

    public void eliminarDocumento(String idDocumento, String usuario) {
        DocumentoEtapa documento = documentoRepository.findById(idDocumento)
                .orElseThrow(() -> new RuntimeException("Documento no encontrado"));
        
        try {
            // Eliminar de S3 si existe
            if (documento.getUrlS3() != null && !documento.getUrlS3().isEmpty()) {
                s3Service.eliminarArchivo(documento.getUrlS3());
            }
        } catch (Exception e) {
            // Log error pero continúa con la eliminación lógica
            System.err.println("Error eliminando archivo de S3: " + e.getMessage());
        }
        
        // Marcar como inactivo en BD
        documento.inactivar(usuario);
        documentoRepository.save(documento);
    }

    public DocumentoEtapaDTO crearDocumento(String idEtapaCaso, Map<String, Object> documentoData, String usuario) {
        try {
            // Validar que la etapa existe
            EtapaCaso etapaCaso = etapaCasoRepository.findById(idEtapaCaso)
                    .orElseThrow(() -> new RuntimeException("Etapa de caso no encontrada: " + idEtapaCaso));
            
            // Crear entidad DocumentoEtapa desde los datos JSON
            DocumentoEtapa documento = new DocumentoEtapa();
            documento.setIdDocumentoEtapa(UUID.randomUUID().toString());
            documento.setEtapaCaso(etapaCaso);
            documento.setNombreDocumento((String) documentoData.get("nombreDocumento"));
            documento.setTipoDocumento((String) documentoData.get("tipoDocumento"));
            documento.setUrlS3((String) documentoData.get("urlS3"));
            documento.setTamanioArchivo(((Number) documentoData.get("tamanioArchivo")).longValue());
            documento.setHashArchivo((String) documentoData.get("hashArchivo"));
            documento.setVersion(((Number) documentoData.getOrDefault("version", 1)).intValue());
            documento.setFechaCreacion(java.time.LocalDate.now());
            documento.setUsuarioCreacion(usuario);
            documento.setActivo("S");
            
            // Guardar en base de datos
            documento = documentoRepository.save(documento);
            
            return mapToDTO(documento);
            
        } catch (Exception e) {
            throw new RuntimeException("Error al crear documento: " + e.getMessage(), e);
        }
    }



    private String extraerExtension(String nombreArchivo) {
        if (nombreArchivo == null || !nombreArchivo.contains(".")) {
            return "unknown";
        }
        return nombreArchivo.substring(nombreArchivo.lastIndexOf(".") + 1).toLowerCase();
    }

    private String calcularHash(byte[] contenido) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(contenido);
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (Exception e) {
            throw new RuntimeException("Error calculando hash", e);
        }
    }

    private DocumentoEtapaDTO mapToDTO(DocumentoEtapa documento) {
        DocumentoEtapaDTO dto = new DocumentoEtapaDTO();
        dto.setIdDocumentoEtapa(documento.getIdDocumentoEtapa());
        dto.setIdEtapaCaso(documento.getIdEtapaCaso());
        dto.setNombreDocumento(documento.getNombreDocumento());
        dto.setTipoDocumento(documento.getTipoDocumento());
        dto.setUrlS3(documento.getUrlS3());
        dto.setTamanioArchivo(documento.getTamanioArchivo());
        dto.setHashArchivo(documento.getHashArchivo());
        dto.setVersion(documento.getVersion());
        dto.setFechaCreacion(documento.getFechaCreacion());
        dto.setUsuarioCreacion(documento.getUsuarioCreacion());
        dto.setFechaModificacion(documento.getFechaModificacion());
        dto.setUsuarioModificacion(documento.getUsuarioModificacion());
        dto.setActivo(documento.getActivo());
        return dto;
    }
}