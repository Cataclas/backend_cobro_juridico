package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CreateDocumentoEtapaDTO;
import com.bancoldex.abogadosexternos.domain.entities.DocumentoEtapa;
import com.bancoldex.abogadosexternos.domain.entities.EtapaCaso;
import com.bancoldex.abogadosexternos.domain.repositories.DocumentoEtapaRepository;
import com.bancoldex.abogadosexternos.domain.repositories.EtapaCasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CreateDocumentoEtapaUseCase {

    @Autowired
    private DocumentoEtapaRepository documentoEtapaRepository;
    
    @Autowired
    private EtapaCasoRepository etapaCasoRepository;

    public String execute(CreateDocumentoEtapaDTO dto, String usuarioCreacion) {
        String id = UUID.randomUUID().toString();
        
        // Buscar la EtapaCaso
        EtapaCaso etapaCaso = etapaCasoRepository.findById(dto.getIdEtapaCaso())
                .orElseThrow(() -> new RuntimeException("Etapa de caso no encontrada: " + dto.getIdEtapaCaso()));
        
        DocumentoEtapa documentoEtapa = new DocumentoEtapa(
            id,
            dto.getIdEtapaCaso(),
            dto.getNombreDocumento(),
            usuarioCreacion
        );
        
        // Establecer la relación JPA
        documentoEtapa.setEtapaCaso(etapaCaso);
        
        documentoEtapa.setTipoDocumento(dto.getTipoDocumento());
        documentoEtapa.setUrlS3(dto.getUrlS3());
        documentoEtapa.setTamanioArchivo(dto.getTamanioArchivo());
        documentoEtapa.setHashArchivo(dto.getHashArchivo());
        documentoEtapa.setVersion(dto.getVersion());
        
        documentoEtapaRepository.save(documentoEtapa);
        return id;
    }
}