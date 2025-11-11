package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CreateCampoDTO;
import com.bancoldex.abogadosexternos.domain.entities.Campo;
import com.bancoldex.abogadosexternos.domain.repositories.CampoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CreateCampoUseCase {

    @Autowired
    private CampoRepository campoRepository;

    public String execute(CreateCampoDTO createCampoDTO, String usuarioCreacion) {
        String id = UUID.randomUUID().toString();
        
        Campo campo = new Campo(
            id,
            createCampoDTO.getNombreCampo(),
            createCampoDTO.getTipoDato(),
            usuarioCreacion
        );
        
        campo.setLongitudMaxima(createCampoDTO.getLongitudMaxima());
        campo.setValoresPermitidos(createCampoDTO.getValoresPermitidos());
        
        campoRepository.save(campo);
        return id;
    }
}