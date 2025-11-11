package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.EtapaCasoDTO;
import com.bancoldex.abogadosexternos.domain.entities.EtapaCaso;
import com.bancoldex.abogadosexternos.domain.repositories.EtapaCasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UpdateEtapaCasoUseCase {

    @Autowired
    private EtapaCasoRepository etapaCasoRepository;

    public void execute(String id, EtapaCasoDTO dto, String usuarioModificacion) {
        EtapaCaso entity = etapaCasoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("EtapaCaso no encontrada"));

        entity.setIdEtapasTipoProceso(dto.getIdEtapasTipoProceso());
        entity.setIdCaso(dto.getIdCaso());
        entity.setFechaInicio(dto.getFechaInicio());
        entity.setFechaFin(dto.getFechaFin());
        entity.setFechaVencimiento(dto.getFechaVencimiento());
        entity.setEstado(dto.getEstado());
        entity.setObservacion(dto.getObservacion());
        entity.actualizar(usuarioModificacion);

        etapaCasoRepository.save(entity);
    }
}