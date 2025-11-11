package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CreateTipoProcesoDTO;
import com.bancoldex.abogadosexternos.domain.entities.TipoProceso;
import com.bancoldex.abogadosexternos.domain.repositories.TipoProcesoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CreateTipoProcesoUseCase {

    @Autowired
    private TipoProcesoRepository tipoProcesoRepository;

    public String execute(CreateTipoProcesoDTO createTipoProcesoDTO, String usuarioCreacion) {
        String id = UUID.randomUUID().toString();
        
        TipoProceso tipoProceso = new TipoProceso(
            id,
            createTipoProcesoDTO.getNombreTipoProceso(),
            usuarioCreacion
        );
        
        tipoProceso.setDescripcion(createTipoProcesoDTO.getDescripcion());
        
        tipoProcesoRepository.save(tipoProceso);
        return id;
    }
}