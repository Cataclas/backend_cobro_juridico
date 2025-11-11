package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CreateJuzgadoDTO;
import com.bancoldex.abogadosexternos.domain.entities.Juzgado;
import com.bancoldex.abogadosexternos.domain.repositories.JuzgadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CreateJuzgadoUseCase {

    @Autowired
    private JuzgadoRepository juzgadoRepository;

    public String execute(CreateJuzgadoDTO dto, String usuarioCreacion) {
        String id = UUID.randomUUID().toString();
        
        Juzgado juzgado = new Juzgado(
            id,
            dto.getNombreJuzgado(),
            dto.getIdCiudad(),
            usuarioCreacion
        );
        
        juzgadoRepository.save(juzgado);
        return id;
    }
}