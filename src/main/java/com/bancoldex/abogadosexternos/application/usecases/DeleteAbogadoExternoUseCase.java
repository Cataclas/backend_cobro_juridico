package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.AbogadoExterno;
import com.bancoldex.abogadosexternos.domain.repositories.AbogadoExternoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Caso de uso para eliminar (desactivar) AbogadoExterno.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
public class DeleteAbogadoExternoUseCase {

    private final AbogadoExternoRepository repository;

    @Autowired
    public DeleteAbogadoExternoUseCase(AbogadoExternoRepository repository) {
        this.repository = repository;
    }

    public void execute(String id, String usuarioModificacion) {
        AbogadoExterno abogado = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Abogado externo no encontrado"));

        // Desactivar en lugar de eliminar físicamente
        abogado.desactivar(usuarioModificacion);
        repository.save(abogado);
    }

    public void hardDelete(String id) {
        if (!repository.findById(id).isPresent()) {
            throw new IllegalArgumentException("Abogado externo no encontrado");
        }
        repository.deleteById(id);
    }
}