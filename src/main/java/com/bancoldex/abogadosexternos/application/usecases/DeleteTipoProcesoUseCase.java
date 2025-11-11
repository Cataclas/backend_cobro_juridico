package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.TipoProceso;
import com.bancoldex.abogadosexternos.domain.repositories.TipoProcesoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeleteTipoProcesoUseCase {

    @Autowired
    private TipoProcesoRepository tipoProcesoRepository;

    public void execute(String id, String usuarioModificacion) {
        TipoProceso tipoProceso = tipoProcesoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipo de proceso no encontrado"));

        tipoProceso.inactivar(usuarioModificacion);
        tipoProcesoRepository.save(tipoProceso);
    }
}