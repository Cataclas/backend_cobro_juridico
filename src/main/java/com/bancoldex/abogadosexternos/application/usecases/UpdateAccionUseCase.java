package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.AccionDTO;
import com.bancoldex.abogadosexternos.domain.entities.Accion;
import com.bancoldex.abogadosexternos.domain.repositories.AccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UpdateAccionUseCase {

    @Autowired
    private AccionRepository accionRepository;

    public void execute(String id, AccionDTO dto, String usuarioModificacion) {
        Accion entity = accionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Accion no encontrada"));

        entity.setNombreAccion(dto.getNombreAccion());
        entity.actualizar(usuarioModificacion);

        accionRepository.save(entity);
    }
}