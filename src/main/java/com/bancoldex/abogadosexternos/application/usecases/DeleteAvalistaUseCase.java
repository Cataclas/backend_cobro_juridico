package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.Avalista;
import com.bancoldex.abogadosexternos.domain.repositories.AvalistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Caso de uso para eliminar (inactivar) un avalista.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional
public class DeleteAvalistaUseCase {

    @Autowired
    private AvalistaRepository avalistaRepository;

    public void execute(String id, String usuarioModificacion) {
        Avalista avalista = avalistaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Avalista con ID " + id + " no encontrado"));

        if (!avalista.estaActivo()) {
            throw new RuntimeException("El avalista ya está inactivo");
        }

        // Inactivar (eliminación lógica)
        avalista.inactivar(usuarioModificacion);

        // Guardar
        avalistaRepository.save(avalista);
    }
}