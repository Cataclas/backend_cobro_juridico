package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CreateEtapaTipoProcesoDTO;
import com.bancoldex.abogadosexternos.domain.entities.EtapaTipoProceso;
import com.bancoldex.abogadosexternos.domain.repositories.EtapaTipoProcesoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CreateEtapaTipoProcesoUseCase {

    @Autowired
    private EtapaTipoProcesoRepository etapaTipoProcesoRepository;

    public String execute(CreateEtapaTipoProcesoDTO dto, String usuarioCreacion) {
        String id = UUID.randomUUID().toString();
        
        EtapaTipoProceso etapaTipoProceso = new EtapaTipoProceso(
            id,
            dto.getIdEtapa(),
            dto.getIdTipoProceso(),
            dto.getOrden(),
            usuarioCreacion
        );
        
        etapaTipoProceso.setDuracionDias(dto.getDuracionDias());
        
        etapaTipoProcesoRepository.save(etapaTipoProceso);
        return id;
    }
}