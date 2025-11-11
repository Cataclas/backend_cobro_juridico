package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CreateContratoCasoDTO;
import com.bancoldex.abogadosexternos.domain.entities.ContratoCaso;
import com.bancoldex.abogadosexternos.domain.repositories.ContratoCasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * Caso de uso para crear ContratoCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional
public class CreateContratoCasoUseCase {

    @Autowired
    private ContratoCasoRepository contratoCasoRepository;

    public String execute(CreateContratoCasoDTO dto, String usuarioCreacion) {
        // Verificar si ya existe la relación
        if (contratoCasoRepository.findByIdContratoAndIdCaso(dto.getIdContrato(), dto.getIdCaso()).isPresent()) {
            throw new RuntimeException("Ya existe una relación entre el contrato y el caso especificados");
        }

        // Generar ID único
        String id = UUID.randomUUID().toString();

        // Crear entidad
        ContratoCaso contratoCaso = new ContratoCaso(id, dto.getIdContrato(), dto.getIdCaso(), usuarioCreacion);

        // Guardar
        contratoCasoRepository.save(contratoCaso);

        return id;
    }
}