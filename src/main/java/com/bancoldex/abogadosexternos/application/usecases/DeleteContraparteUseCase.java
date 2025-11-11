package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.Contraparte;
import com.bancoldex.abogadosexternos.domain.repositories.ContraparteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Caso de uso para eliminar (inactivar) una contraparte.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional
public class DeleteContraparteUseCase {

    @Autowired
    private ContraparteRepository contraparteRepository;

    public void execute(String id, String usuarioModificacion) {
        Contraparte contraparte = contraparteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contraparte con ID " + id + " no encontrada"));

        if (!contraparte.estaActivo()) {
            throw new RuntimeException("La contraparte ya está inactiva");
        }

        // Inactivar (eliminación lógica)
        contraparte.inactivar(usuarioModificacion);

        // Guardar
        contraparteRepository.save(contraparte);
    }
}