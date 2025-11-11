package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.Juzgado;
import com.bancoldex.abogadosexternos.domain.repositories.JuzgadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeleteJuzgadoUseCase {

    @Autowired
    private JuzgadoRepository juzgadoRepository;

    public void execute(String id, String usuarioModificacion) {
        Juzgado entity = juzgadoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Juzgado no encontrado"));

        entity.inactivar(usuarioModificacion);
        juzgadoRepository.save(entity);
    }
}