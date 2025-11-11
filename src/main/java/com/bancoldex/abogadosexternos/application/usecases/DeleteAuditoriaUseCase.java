package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.repositories.AuditoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeleteAuditoriaUseCase {

    @Autowired
    private AuditoriaRepository auditoriaRepository;

    public void execute(String id) {
        if (!auditoriaRepository.existsById(id)) {
            throw new RuntimeException("Auditoría no encontrada");
        }
        auditoriaRepository.deleteById(id);
    }
}