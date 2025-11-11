package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CreateEtapaDTO;
import com.bancoldex.abogadosexternos.domain.entities.Etapa;
import com.bancoldex.abogadosexternos.domain.repositories.EtapaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CreateEtapaUseCase {

    @Autowired
    private EtapaRepository etapaRepository;

    public String execute(CreateEtapaDTO createEtapaDTO, String usuarioCreacion) {
        String id = UUID.randomUUID().toString();
        
        Etapa etapa = new Etapa(
            id,
            createEtapaDTO.getNombreEtapa(),
            usuarioCreacion
        );
        
        etapaRepository.save(etapa);
        return id;
    }
}