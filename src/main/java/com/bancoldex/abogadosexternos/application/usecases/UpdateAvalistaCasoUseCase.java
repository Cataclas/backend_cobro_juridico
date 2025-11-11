package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.UpdateAvalistaCasoDTO;
import com.bancoldex.abogadosexternos.domain.entities.AvalistaCaso;
import com.bancoldex.abogadosexternos.domain.repositories.AvalistaCasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Caso de uso para actualizar AvalistaCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional
public class UpdateAvalistaCasoUseCase {

    @Autowired
    private AvalistaCasoRepository avalistaCasoRepository;

    public void execute(String id, UpdateAvalistaCasoDTO dto, String usuarioModificacion) {
        AvalistaCaso avalistaCaso = avalistaCasoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("AvalistaCaso no encontrado con ID: " + id));

        // Verificar si la nueva relación ya existe (si cambió)
        if (!avalistaCaso.getIdAvalista().equals(dto.getIdAvalista()) || 
            !avalistaCaso.getIdCaso().equals(dto.getIdCaso())) {
            
            if (avalistaCasoRepository.findByIdAvalistaAndIdCaso(dto.getIdAvalista(), dto.getIdCaso()).isPresent()) {
                throw new RuntimeException("Ya existe una relación entre el avalista y el caso especificados");
            }
        }

        // Actualizar campos
        avalistaCaso.setIdAvalista(dto.getIdAvalista());
        avalistaCaso.setIdCaso(dto.getIdCaso());

        avalistaCaso.marcarComoModificado(usuarioModificacion);

        // Guardar
        avalistaCasoRepository.save(avalistaCaso);
    }
}