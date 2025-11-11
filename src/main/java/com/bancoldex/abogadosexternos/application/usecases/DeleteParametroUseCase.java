package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.Parametro;
import com.bancoldex.abogadosexternos.domain.repositories.ParametroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeleteParametroUseCase {

    @Autowired
    private ParametroRepository parametroRepository;

    public void execute(String id, String usuarioModificacion) {
        Parametro parametro = parametroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parámetro no encontrado"));

        if (!parametro.esModificable()) {
            throw new RuntimeException("Este parámetro no es modificable");
        }

        parametro.inactivar(usuarioModificacion);
        parametroRepository.save(parametro);
    }
}