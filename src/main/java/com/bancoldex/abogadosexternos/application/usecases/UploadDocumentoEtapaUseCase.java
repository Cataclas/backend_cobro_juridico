package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.UploadDocumentoDTO;
import com.bancoldex.abogadosexternos.domain.entities.DocumentoEtapa;
import com.bancoldex.abogadosexternos.domain.entities.EtapaCaso;
import com.bancoldex.abogadosexternos.domain.repositories.DocumentoEtapaRepository;
import com.bancoldex.abogadosexternos.domain.repositories.EtapaCasoRepository;
import com.bancoldex.abogadosexternos.infrastructure.services.S3Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.UUID;

@Service
public class UploadDocumentoEtapaUseCase {

    @Autowired
    private DocumentoEtapaRepository documentoEtapaRepository;

    @Autowired
    private EtapaCasoRepository etapaCasoRepository;

    @Autowired
    private S3Service s3Service;

    public String execute(MultipartFile file, UploadDocumentoDTO dto, String usuarioCreacion) {
        try {
            // Validar archivo
            if (file.isEmpty()) {
                throw new RuntimeException("El archivo no puede estar vacío");
            }

            // Subir archivo a S3
            String urlS3 = s3Service.uploadFile(file, dto.getIdEtapaCaso());

            // Calcular hash del archivo
            String hashArchivo = s3Service.calculateFileHash(file);

            // Obtener EtapaCaso
            EtapaCaso etapaCaso = etapaCasoRepository.findById(dto.getIdEtapaCaso())
                .orElseThrow(() -> new RuntimeException("EtapaCaso no encontrada"));

            // Crear entidad DocumentoEtapa
            DocumentoEtapa documento = new DocumentoEtapa();
            documento.setIdDocumentoEtapa(UUID.randomUUID().toString());
            documento.setEtapaCaso(etapaCaso);
            documento.setNombreDocumento(file.getOriginalFilename());
            documento.setTipoDocumento(dto.getTipoDocumento());
            documento.setUrlS3(urlS3);
            documento.setTamanioArchivo(file.getSize());
            documento.setHashArchivo(hashArchivo);
            documento.setVersion(1);
            documento.setFechaCreacion(LocalDate.now());
            documento.setUsuarioCreacion(usuarioCreacion);
            documento.setActivo("S");

            // Guardar en base de datos
            DocumentoEtapa documentoGuardado = documentoEtapaRepository.save(documento);

            return documentoGuardado.getIdDocumentoEtapa();

        } catch (Exception e) {
            throw new RuntimeException("Error al cargar documento: " + e.getMessage(), e);
        }
    }
}