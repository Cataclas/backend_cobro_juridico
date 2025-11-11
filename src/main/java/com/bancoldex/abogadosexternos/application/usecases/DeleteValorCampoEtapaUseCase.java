package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.ValorCampoEtapa;
import com.bancoldex.abogadosexternos.domain.repositories.ValorCampoEtapaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeleteValorCampoEtapaUseCase {

    @Autowired
    private ValorCampoEtapaRepository valorCampoEtapaRepository;

    public void execute(String id, String usuarioModificacion) {
        ValorCampoEtapa entity = valorCampoEtapaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ValorCampoEtapa no encontrado"));

        entity.inactivar(usuarioModificacion);
        valorCampoEtapaRepository.save(entity);
    }
}