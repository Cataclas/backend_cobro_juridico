package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CreateContratoDTO;
import com.bancoldex.abogadosexternos.domain.entities.Contrato;
import com.bancoldex.abogadosexternos.domain.repositories.ContratoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * Caso de uso para crear un contrato.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional
public class CreateContratoUseCase {

    @Autowired
    private ContratoRepository contratoRepository;

    public String execute(CreateContratoDTO contratoDTO, String usuarioCreacion) {
        // Verificar si ya existe un contrato con el mismo número
        if (contratoRepository.findByNumContrato(contratoDTO.getNumContrato()).isPresent()) {
            throw new RuntimeException("Ya existe un contrato con el número: " + contratoDTO.getNumContrato());
        }

        // Generar ID único
        String idContrato = UUID.randomUUID().toString();

        // Crear entidad
        Contrato contrato = new Contrato(
            idContrato,
            contratoDTO.getClaseContrato(),
            contratoDTO.getNumContrato(),
            usuarioCreacion
        );



        // Guardar
        contratoRepository.save(contrato);

        return idContrato;
    }
}