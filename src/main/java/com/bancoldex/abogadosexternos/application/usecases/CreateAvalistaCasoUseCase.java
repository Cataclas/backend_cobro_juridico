package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CreateAvalistaCasoDTO;
import com.bancoldex.abogadosexternos.domain.entities.AvalistaCaso;
import com.bancoldex.abogadosexternos.domain.repositories.AvalistaCasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * Caso de uso para crear AvalistaCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional
public class CreateAvalistaCasoUseCase {

    @Autowired
    private AvalistaCasoRepository avalistaCasoRepository;

    public String execute(CreateAvalistaCasoDTO dto, String usuarioCreacion) {
        // Verificar si ya existe la relación
        if (avalistaCasoRepository.findByIdAvalistaAndIdCaso(dto.getIdAvalista(), dto.getIdCaso()).isPresent()) {
            throw new RuntimeException("Ya existe una relación entre el avalista y el caso especificados");
        }

        // Generar ID único
        String id = UUID.randomUUID().toString();

        // Crear entidad
        AvalistaCaso avalistaCaso = new AvalistaCaso(id, dto.getIdAvalista(), dto.getIdCaso(), usuarioCreacion);


        // Guardar
        avalistaCasoRepository.save(avalistaCaso);

        return id;
    }
}