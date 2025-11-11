package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CreateContraparteDTO;
import com.bancoldex.abogadosexternos.domain.entities.Contraparte;
import com.bancoldex.abogadosexternos.domain.repositories.ContraparteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * Caso de uso para crear una contraparte.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional
public class CreateContraparteUseCase {

    @Autowired
    private ContraparteRepository contraparteRepository;

    public String execute(CreateContraparteDTO contraparteDTO, String usuarioCreacion) {
        // Verificar si ya existe una contraparte con el mismo número de identificación
        if (contraparteRepository.findByNumIdentificacion(contraparteDTO.getNumIdentificacion()).isPresent()) {
            throw new RuntimeException("Ya existe una contraparte con el número de identificación: " + contraparteDTO.getNumIdentificacion());
        }

        // Generar ID único
        String idContraparte = UUID.randomUUID().toString();

        // Crear entidad
        Contraparte contraparte = new Contraparte(
            idContraparte,
            contraparteDTO.getTipoIdentificacion(),
            contraparteDTO.getNumIdentificacion(),
            usuarioCreacion
        );

        // Mapear campos opcionales
        contraparte.setRazonSocial(contraparteDTO.getRazonSocial());
        contraparte.setNombreCompleto(contraparteDTO.getNombreCompleto());

        // Guardar
        contraparteRepository.save(contraparte);

        return idContraparte;
    }
}