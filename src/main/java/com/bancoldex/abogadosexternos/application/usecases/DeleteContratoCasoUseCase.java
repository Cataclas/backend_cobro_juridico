package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.ContratoCaso;
import com.bancoldex.abogadosexternos.domain.repositories.ContratoCasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Caso de uso para eliminar ContratoCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional
public class DeleteContratoCasoUseCase {

    @Autowired
    private ContratoCasoRepository contratoCasoRepository;

    public void execute(String id, String usuarioModificacion) {
        ContratoCaso contratoCaso = contratoCasoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ContratoCaso no encontrado con ID: " + id));

        // Desactivar en lugar de eliminar físicamente
        contratoCaso.desactivar(usuarioModificacion);
        contratoCasoRepository.save(contratoCaso);
    }
}