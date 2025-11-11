package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.Caso;
import com.bancoldex.abogadosexternos.domain.exceptions.CasoNotFoundException;
import com.bancoldex.abogadosexternos.domain.repositories.CasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Caso de uso para eliminar (inactivar) un caso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional
public class DeleteCasoUseCase {

    @Autowired
    private CasoRepository casoRepository;

    public void execute(String id, String usuarioModificacion) {
        Caso caso = casoRepository.findById(id)
                .orElseThrow(() -> new CasoNotFoundException(id));

        if (!caso.estaActivo()) {
            throw new RuntimeException("El caso ya está inactivo");
        }

        // Inactivar (eliminación lógica)
        caso.inactivar(usuarioModificacion);

        // Guardar
        casoRepository.save(caso);
    }
}