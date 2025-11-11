package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CreateParametroDTO;
import com.bancoldex.abogadosexternos.domain.entities.Parametro;
import com.bancoldex.abogadosexternos.domain.repositories.ParametroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CreateParametroUseCase {

    @Autowired
    private ParametroRepository parametroRepository;

    public String execute(CreateParametroDTO dto, String usuarioCreacion) {
        String id = UUID.randomUUID().toString();
        
        Parametro parametro = new Parametro(
            id,
            dto.getCategoria(),
            dto.getNombreParametro(),
            dto.getValorParametro(),
            usuarioCreacion
        );
        
        parametro.setDescripcion(dto.getDescripcion());
        parametro.setModificable(dto.getModificable());
        
        parametroRepository.save(parametro);
        return id;
    }
}