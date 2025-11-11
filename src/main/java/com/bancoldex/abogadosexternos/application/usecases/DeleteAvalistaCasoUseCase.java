package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.AvalistaCaso;
import com.bancoldex.abogadosexternos.domain.repositories.AvalistaCasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Caso de uso para eliminar AvalistaCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional
public class DeleteAvalistaCasoUseCase {

    @Autowired
    private AvalistaCasoRepository avalistaCasoRepository;

    public void execute(String id, String usuarioModificacion) {
        AvalistaCaso avalistaCaso = avalistaCasoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("AvalistaCaso no encontrado con ID: " + id));

        // Desactivar en lugar de eliminar físicamente
        avalistaCaso.desactivar(usuarioModificacion);
        avalistaCasoRepository.save(avalistaCaso);
    }
}