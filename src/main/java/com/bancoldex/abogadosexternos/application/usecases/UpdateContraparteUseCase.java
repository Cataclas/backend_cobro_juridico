package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.ContraparteDTO;
import com.bancoldex.abogadosexternos.domain.entities.Contraparte;
import com.bancoldex.abogadosexternos.domain.repositories.ContraparteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Caso de uso para actualizar una contraparte.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional
public class UpdateContraparteUseCase {

    @Autowired
    private ContraparteRepository contraparteRepository;

    public void execute(String id, ContraparteDTO contraparteDTO, String usuarioModificacion) {
        Contraparte contraparte = contraparteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contraparte con ID " + id + " no encontrada"));

        if (!contraparte.estaActivo()) {
            throw new RuntimeException("No se puede actualizar una contraparte inactiva");
        }

        // Verificar si el nuevo número de identificación ya existe en otra contraparte
        if (!contraparte.getNumIdentificacion().equals(contraparteDTO.getNumIdentificacion())) {
            contraparteRepository.findByNumIdentificacion(contraparteDTO.getNumIdentificacion())
                    .ifPresent(existing -> {
                        if (!existing.getIdContraparte().equals(id)) {
                            throw new RuntimeException("Ya existe una contraparte con el número de identificación: " + contraparteDTO.getNumIdentificacion());
                        }
                    });
        }

        // Actualizar campos
        contraparte.setTipoIdentificacion(contraparteDTO.getTipoIdentificacion());
        contraparte.setNumIdentificacion(contraparteDTO.getNumIdentificacion());
        contraparte.setRazonSocial(contraparteDTO.getRazonSocial());
        contraparte.setNombreCompleto(contraparteDTO.getNombreCompleto());

        // Actualizar auditoría
        contraparte.actualizar(usuarioModificacion);

        // Guardar
        contraparteRepository.save(contraparte);
    }
}