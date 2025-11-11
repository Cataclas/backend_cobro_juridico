package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.TipoProcesoDTO;
import com.bancoldex.abogadosexternos.domain.entities.TipoProceso;
import com.bancoldex.abogadosexternos.domain.repositories.TipoProcesoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UpdateTipoProcesoUseCase {

    @Autowired
    private TipoProcesoRepository tipoProcesoRepository;

    public void execute(String id, TipoProcesoDTO tipoProcesoDTO, String usuarioModificacion) {
        TipoProceso tipoProceso = tipoProcesoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipo de proceso no encontrado"));

        tipoProceso.setNombreTipoProceso(tipoProcesoDTO.getNombreTipoProceso());
        tipoProceso.setDescripcion(tipoProcesoDTO.getDescripcion());
        tipoProceso.actualizar(usuarioModificacion);

        tipoProcesoRepository.save(tipoProceso);
    }
}