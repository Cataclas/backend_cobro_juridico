package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.DocumentoEtapaDTO;
import com.bancoldex.abogadosexternos.domain.entities.DocumentoEtapa;
import com.bancoldex.abogadosexternos.domain.repositories.DocumentoEtapaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GetDocumentoEtapaUseCase {

    @Autowired
    private DocumentoEtapaRepository documentoEtapaRepository;

    public Optional<DocumentoEtapaDTO> findById(String id) {
        return documentoEtapaRepository.findById(id)
                .filter(DocumentoEtapa::estaActivo)
                .map(this::convertToDTO);
    }

    public List<DocumentoEtapaDTO> findAll() {
        return documentoEtapaRepository.findByActivo("S")
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Page<DocumentoEtapaDTO> findAll(Pageable pageable) {
        return documentoEtapaRepository.findAll(pageable)
                .map(this::convertToDTO);
    }

    public List<DocumentoEtapaDTO> findByEtapaCaso(String idEtapaCaso) {
        return documentoEtapaRepository.findByIdEtapaCaso(idEtapaCaso)
                .stream()
                .filter(DocumentoEtapa::estaActivo)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<DocumentoEtapaDTO> findByTipo(String tipoDocumento) {
        return documentoEtapaRepository.findByTipoDocumento(tipoDocumento)
                .stream()
                .filter(DocumentoEtapa::estaActivo)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private DocumentoEtapaDTO convertToDTO(DocumentoEtapa entity) {
        DocumentoEtapaDTO dto = new DocumentoEtapaDTO();
        dto.setIdDocumentoEtapa(entity.getIdDocumentoEtapa());
        dto.setIdEtapaCaso(entity.getIdEtapaCaso());
        dto.setNombreDocumento(entity.getNombreDocumento());
        dto.setTipoDocumento(entity.getTipoDocumento());
        dto.setUrlS3(entity.getUrlS3());
        dto.setTamanioArchivo(entity.getTamanioArchivo());
        dto.setHashArchivo(entity.getHashArchivo());
        dto.setVersion(entity.getVersion());
        dto.setFechaCreacion(entity.getFechaCreacion());
        dto.setUsuarioCreacion(entity.getUsuarioCreacion());
        dto.setFechaModificacion(entity.getFechaModificacion());
        dto.setUsuarioModificacion(entity.getUsuarioModificacion());
        dto.setActivo(entity.getActivo());
        return dto;
    }
}