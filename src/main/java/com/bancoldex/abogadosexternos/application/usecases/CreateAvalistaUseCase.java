package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CreateAvalistaDTO;
import com.bancoldex.abogadosexternos.domain.entities.Avalista;
import com.bancoldex.abogadosexternos.domain.repositories.AvalistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * Caso de uso para crear un avalista.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional
public class CreateAvalistaUseCase {

    @Autowired
    private AvalistaRepository avalistaRepository;

    public String execute(CreateAvalistaDTO avalistaDTO, String usuarioCreacion) {
        // Verificar si ya existe un avalista con el mismo número de identificación
        if (avalistaRepository.findByNumIdentificacion(avalistaDTO.getNumIdentificacion()).isPresent()) {
            throw new RuntimeException("Ya existe un avalista con el número de identificación: " + avalistaDTO.getNumIdentificacion());
        }

        // Generar ID único
        String idAvalista = UUID.randomUUID().toString();

        // Crear entidad
        Avalista avalista = new Avalista(
            idAvalista,
            avalistaDTO.getTipoIdentificacion(),
            avalistaDTO.getNumIdentificacion(),
            usuarioCreacion
        );

        // Mapear campos opcionales
        avalista.setNombreCompleto(avalistaDTO.getNombreCompleto());

        // Guardar
        avalistaRepository.save(avalista);

        return idAvalista;
    }
}