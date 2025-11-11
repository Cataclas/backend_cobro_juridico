package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.EtapaTipoProceso;
import com.bancoldex.abogadosexternos.domain.repositories.EtapaTipoProcesoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeleteEtapaTipoProcesoUseCase {

    @Autowired
    private EtapaTipoProcesoRepository etapaTipoProcesoRepository;

    public void execute(String id, String usuarioModificacion) {
        EtapaTipoProceso entity = etapaTipoProcesoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("EtapaTipoProceso no encontrada"));

        entity.inactivar(usuarioModificacion);
        etapaTipoProcesoRepository.save(entity);
    }
}