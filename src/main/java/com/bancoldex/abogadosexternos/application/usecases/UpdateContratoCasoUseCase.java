package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.UpdateContratoCasoDTO;
import com.bancoldex.abogadosexternos.domain.entities.ContratoCaso;
import com.bancoldex.abogadosexternos.domain.repositories.ContratoCasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Caso de uso para actualizar ContratoCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional
public class UpdateContratoCasoUseCase {

    @Autowired
    private ContratoCasoRepository contratoCasoRepository;

    public void execute(String id, UpdateContratoCasoDTO dto, String usuarioModificacion) {
        ContratoCaso contratoCaso = contratoCasoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ContratoCaso no encontrado con ID: " + id));

        // Verificar si la nueva relación ya existe (si cambió)
        if (!contratoCaso.getIdContrato().equals(dto.getIdContrato()) || 
            !contratoCaso.getIdCaso().equals(dto.getIdCaso())) {
            
            if (contratoCasoRepository.findByIdContratoAndIdCaso(dto.getIdContrato(), dto.getIdCaso()).isPresent()) {
                throw new RuntimeException("Ya existe una relación entre el contrato y el caso especificados");
            }
        }

        // Actualizar campos
        contratoCaso.setIdContrato(dto.getIdContrato());
        contratoCaso.setIdCaso(dto.getIdCaso());
        contratoCaso.marcarComoModificado(usuarioModificacion);

        // Guardar
        contratoCasoRepository.save(contratoCaso);
    }
}