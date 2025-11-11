package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.UpdateContraparteCasoDTO;
import com.bancoldex.abogadosexternos.domain.entities.ContraparteCaso;
import com.bancoldex.abogadosexternos.domain.repositories.ContraparteCasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Caso de uso para actualizar ContraparteCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
public class UpdateContraparteCasoUseCase {

    @Autowired
    private ContraparteCasoRepository contraparteCasoRepository;

    public void execute(String id, UpdateContraparteCasoDTO dto, String usuario) {
        Optional<ContraparteCaso> contraparteCasoOpt = contraparteCasoRepository.findById(id);
        if (contraparteCasoOpt.isEmpty()) {
            throw new RuntimeException("Relación Contraparte-Caso no encontrada");
        }

        ContraparteCaso contraparteCaso = contraparteCasoOpt.get();
        
        if (dto.getIdContraparte() != null) {
            contraparteCaso.setIdContraparte(dto.getIdContraparte());
        }
        if (dto.getIdCaso() != null) {
            contraparteCaso.setIdCaso(dto.getIdCaso());
        }
        
        contraparteCaso.marcarComoModificado(usuario);
        contraparteCasoRepository.update(contraparteCaso);
    }
}