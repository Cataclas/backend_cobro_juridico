package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.EtapaCaso;
import com.bancoldex.abogadosexternos.domain.repositories.EtapaCasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeleteEtapaCasoUseCase {

    @Autowired
    private EtapaCasoRepository etapaCasoRepository;

    public void execute(String id, String usuarioModificacion) {
        EtapaCaso entity = etapaCasoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("EtapaCaso no encontrada"));

        entity.inactivar(usuarioModificacion);
        etapaCasoRepository.save(entity);
    }
}