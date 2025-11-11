package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CreateCampoEtapaDTO;
import com.bancoldex.abogadosexternos.domain.entities.CampoEtapa;
import com.bancoldex.abogadosexternos.domain.repositories.CampoEtapaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CreateCampoEtapaUseCase {

    @Autowired
    private CampoEtapaRepository campoEtapaRepository;

    public String execute(CreateCampoEtapaDTO dto, String usuarioCreacion) {
        String id = UUID.randomUUID().toString();
        
        CampoEtapa campoEtapa = new CampoEtapa(
            id,
            dto.getIdCampo(),
            dto.getIdEtapasTipoProceso(),
            dto.getOrden(),
            dto.getIdRolResponsable(),
            dto.getTamanioInput(),
            usuarioCreacion
        );
        
        campoEtapa.setObligatorio(dto.getObligatorio());
        
        campoEtapaRepository.save(campoEtapa);
        return id;
    }
}