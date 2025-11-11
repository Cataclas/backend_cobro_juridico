package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CreateContraparteCasoDTO;
import com.bancoldex.abogadosexternos.domain.entities.ContraparteCaso;
import com.bancoldex.abogadosexternos.domain.repositories.ContraparteCasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * Caso de uso para crear ContraparteCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
public class CreateContraparteCasoUseCase {

    @Autowired
    private ContraparteCasoRepository contraparteCasoRepository;

    public String execute(CreateContraparteCasoDTO dto, String usuario) {
        ContraparteCaso contraparteCaso = new ContraparteCaso(
            UUID.randomUUID().toString(),
            dto.getIdContraparte(),
            dto.getIdCaso(),
            usuario
        );
        
        return contraparteCasoRepository.save(contraparteCaso);
    }
}