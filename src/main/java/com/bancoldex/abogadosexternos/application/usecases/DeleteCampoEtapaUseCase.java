package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.CampoEtapa;
import com.bancoldex.abogadosexternos.domain.repositories.CampoEtapaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeleteCampoEtapaUseCase {

    @Autowired
    private CampoEtapaRepository campoEtapaRepository;

    public void execute(String id, String usuarioModificacion) {
        CampoEtapa entity = campoEtapaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("CampoEtapa no encontrado"));

        entity.inactivar(usuarioModificacion);
        campoEtapaRepository.save(entity);
    }
}