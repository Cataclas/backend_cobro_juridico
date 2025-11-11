package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.AvalistaDTO;
import com.bancoldex.abogadosexternos.domain.entities.Avalista;
import com.bancoldex.abogadosexternos.domain.repositories.AvalistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Caso de uso para actualizar un avalista.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional
public class UpdateAvalistaUseCase {

    @Autowired
    private AvalistaRepository avalistaRepository;

    public void execute(String id, AvalistaDTO avalistaDTO, String usuarioModificacion) {
        Avalista avalista = avalistaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Avalista con ID " + id + " no encontrado"));

        if (!avalista.estaActivo()) {
            throw new RuntimeException("No se puede actualizar un avalista inactivo");
        }

        // Verificar si el nuevo número de identificación ya existe en otro avalista
        if (!avalista.getNumIdentificacion().equals(avalistaDTO.getNumIdentificacion())) {
            avalistaRepository.findByNumIdentificacion(avalistaDTO.getNumIdentificacion())
                    .ifPresent(existing -> {
                        if (!existing.getIdAvalista().equals(id)) {
                            throw new RuntimeException("Ya existe un avalista con el número de identificación: " + avalistaDTO.getNumIdentificacion());
                        }
                    });
        }

        // Actualizar campos
        avalista.setTipoIdentificacion(avalistaDTO.getTipoIdentificacion());
        avalista.setNumIdentificacion(avalistaDTO.getNumIdentificacion());
        avalista.setNombreCompleto(avalistaDTO.getNombreCompleto());

        // Actualizar auditoría
        avalista.actualizar(usuarioModificacion);

        // Guardar
        avalistaRepository.save(avalista);
    }
}