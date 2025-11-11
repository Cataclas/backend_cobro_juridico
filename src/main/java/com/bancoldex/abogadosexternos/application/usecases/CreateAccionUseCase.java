package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CreateAccionDTO;
import com.bancoldex.abogadosexternos.domain.entities.Accion;
import com.bancoldex.abogadosexternos.domain.repositories.AccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CreateAccionUseCase {

    @Autowired
    private AccionRepository accionRepository;

    public String execute(CreateAccionDTO dto, String usuarioCreacion) {
        String id = UUID.randomUUID().toString();
        
        Accion accion = new Accion(id, dto.getNombreAccion(), usuarioCreacion);
        
        accionRepository.save(accion);
        return id;
    }
}