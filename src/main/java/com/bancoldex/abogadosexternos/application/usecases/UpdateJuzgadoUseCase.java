package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.JuzgadoDTO;
import com.bancoldex.abogadosexternos.domain.entities.Juzgado;
import com.bancoldex.abogadosexternos.domain.repositories.JuzgadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UpdateJuzgadoUseCase {

    @Autowired
    private JuzgadoRepository juzgadoRepository;

    public void execute(String id, JuzgadoDTO dto, String usuarioModificacion) {
        Juzgado entity = juzgadoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Juzgado no encontrado"));

        entity.setNombreJuzgado(dto.getNombreJuzgado());
        entity.setIdCiudad(dto.getIdCiudad());
        entity.actualizar(usuarioModificacion);

        juzgadoRepository.save(entity);
    }
}