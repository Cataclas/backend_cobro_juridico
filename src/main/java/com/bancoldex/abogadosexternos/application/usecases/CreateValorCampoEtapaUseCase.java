package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CreateValorCampoEtapaDTO;
import com.bancoldex.abogadosexternos.domain.entities.ValorCampoEtapa;
import com.bancoldex.abogadosexternos.domain.repositories.ValorCampoEtapaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CreateValorCampoEtapaUseCase {

    @Autowired
    private ValorCampoEtapaRepository valorCampoEtapaRepository;

    public String execute(CreateValorCampoEtapaDTO dto, String usuarioCreacion) {
        String id = UUID.randomUUID().toString();
        
        ValorCampoEtapa valorCampoEtapa = new ValorCampoEtapa(
            id,
            dto.getIdCaso(),
            dto.getIdCamposEtapa(),
            usuarioCreacion
        );
        
        valorCampoEtapa.setValor(dto.getValor());
        
        valorCampoEtapaRepository.save(valorCampoEtapa);
        return id;
    }
}