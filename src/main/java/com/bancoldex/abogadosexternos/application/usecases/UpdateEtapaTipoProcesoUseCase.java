package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.EtapaTipoProcesoDTO;
import com.bancoldex.abogadosexternos.domain.entities.EtapaTipoProceso;
import com.bancoldex.abogadosexternos.domain.repositories.EtapaTipoProcesoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UpdateEtapaTipoProcesoUseCase {

    @Autowired
    private EtapaTipoProcesoRepository etapaTipoProcesoRepository;

    public void execute(String id, EtapaTipoProcesoDTO dto, String usuarioModificacion) {
        EtapaTipoProceso entity = etapaTipoProcesoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("EtapaTipoProceso no encontrada"));

        entity.setIdEtapa(dto.getIdEtapa());
        entity.setIdTipoProceso(dto.getIdTipoProceso());
        entity.setOrden(dto.getOrden());
        entity.setDuracionDias(dto.getDuracionDias());
        entity.actualizar(usuarioModificacion);

        etapaTipoProcesoRepository.save(entity);
    }
}