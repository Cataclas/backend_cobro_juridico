package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.UpdateContratoDTO;
import com.bancoldex.abogadosexternos.domain.entities.Contrato;
import com.bancoldex.abogadosexternos.domain.repositories.ContratoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Caso de uso para actualizar un contrato.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional
public class UpdateContratoUseCase {

    @Autowired
    private ContratoRepository contratoRepository;

    public void execute(String idContrato, UpdateContratoDTO contratoDTO, String usuarioModificacion) {
        Contrato contrato = contratoRepository.findById(idContrato)
            .orElseThrow(() -> new RuntimeException("Contrato no encontrado con ID: " + idContrato));

        // Actualizar campos
        contrato.setClaseContrato(contratoDTO.getClaseContrato());
        contrato.setNumContrato(contratoDTO.getNumContrato());
        
        // Actualizar auditoría
        contrato.actualizar(usuarioModificacion);

        // Guardar
        contratoRepository.save(contrato);
    }
}