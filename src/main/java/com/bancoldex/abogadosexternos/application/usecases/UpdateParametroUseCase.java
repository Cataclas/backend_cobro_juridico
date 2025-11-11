package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.ParametroDTO;
import com.bancoldex.abogadosexternos.domain.entities.Parametro;
import com.bancoldex.abogadosexternos.domain.repositories.ParametroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UpdateParametroUseCase {

    @Autowired
    private ParametroRepository parametroRepository;

    public void execute(String id, ParametroDTO dto, String usuarioModificacion) {
        Parametro parametro = parametroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parámetro no encontrado"));

        if (!parametro.esModificable()) {
            throw new RuntimeException("Este parámetro no es modificable");
        }

        parametro.setCategoria(dto.getCategoria());
        parametro.setNombreParametro(dto.getNombreParametro());
        parametro.setValorParametro(dto.getValorParametro());
        parametro.setDescripcion(dto.getDescripcion());
        parametro.actualizar(usuarioModificacion);

        parametroRepository.save(parametro);
    }
}