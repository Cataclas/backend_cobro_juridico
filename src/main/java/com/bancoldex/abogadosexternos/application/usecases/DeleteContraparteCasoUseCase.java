package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.repositories.ContraparteCasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Caso de uso para eliminar ContraparteCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
public class DeleteContraparteCasoUseCase {

    @Autowired
    private ContraparteCasoRepository contraparteCasoRepository;

    public void execute(String id, String usuario) {
        contraparteCasoRepository.delete(id, usuario);
    }
}