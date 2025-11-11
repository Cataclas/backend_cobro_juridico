package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.Contrato;
import com.bancoldex.abogadosexternos.domain.repositories.ContratoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Caso de uso para eliminar (inactivar) un contrato.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional
public class DeleteContratoUseCase {

    @Autowired
    private ContratoRepository contratoRepository;

    public void execute(String id, String usuarioModificacion) {
        Contrato contrato = contratoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contrato con ID " + id + " no encontrado"));

        if (!contrato.estaActivo()) {
            throw new RuntimeException("El contrato ya está inactivo");
        }

        // Inactivar (eliminación lógica)
        contrato.inactivar(usuarioModificacion);

        // Guardar
        contratoRepository.save(contrato);
    }
}