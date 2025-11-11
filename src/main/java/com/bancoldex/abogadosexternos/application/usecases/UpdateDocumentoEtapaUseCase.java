package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.DocumentoEtapaDTO;
import com.bancoldex.abogadosexternos.domain.entities.DocumentoEtapa;
import com.bancoldex.abogadosexternos.domain.repositories.DocumentoEtapaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UpdateDocumentoEtapaUseCase {

    @Autowired
    private DocumentoEtapaRepository documentoEtapaRepository;

    public void execute(String id, DocumentoEtapaDTO dto, String usuarioModificacion) {
        DocumentoEtapa entity = documentoEtapaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("DocumentoEtapa no encontrado"));

        entity.setIdEtapaCaso(dto.getIdEtapaCaso());
        entity.setNombreDocumento(dto.getNombreDocumento());
        entity.setTipoDocumento(dto.getTipoDocumento());
        entity.setUrlS3(dto.getUrlS3());
        entity.setTamanioArchivo(dto.getTamanioArchivo());
        entity.setHashArchivo(dto.getHashArchivo());
        entity.setVersion(dto.getVersion());
        entity.actualizar(usuarioModificacion);

        documentoEtapaRepository.save(entity);
    }
}