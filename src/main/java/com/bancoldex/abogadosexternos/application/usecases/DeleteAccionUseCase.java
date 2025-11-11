package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.Accion;
import com.bancoldex.abogadosexternos.domain.repositories.AccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeleteAccionUseCase {

    @Autowired
    private AccionRepository accionRepository;

    public void execute(String id, String usuarioModificacion) {
        Accion entity = accionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Accion no encontrada"));

        entity.inactivar(usuarioModificacion);
        accionRepository.save(entity);
    }
}