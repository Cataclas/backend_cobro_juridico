package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.ValorCampoEtapaDTO;
import com.bancoldex.abogadosexternos.domain.entities.ValorCampoEtapa;
import com.bancoldex.abogadosexternos.domain.repositories.ValorCampoEtapaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UpdateValorCampoEtapaUseCase {

    @Autowired
    private ValorCampoEtapaRepository valorCampoEtapaRepository;
    
    @Autowired
    private CreateHistoricoValoresCamposUseCase createHistoricoUseCase;

    public void execute(String id, ValorCampoEtapaDTO dto, String usuarioModificacion) {
        ValorCampoEtapa entity = valorCampoEtapaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ValorCampoEtapa no encontrado"));

        // Guardar valor anterior para histórico
        String valorAnterior = entity.getValor();
        String valorNuevo = dto.getValor();
        
        // Solo registrar en histórico si el valor cambió
        if (!java.util.Objects.equals(valorAnterior, valorNuevo)) {
            createHistoricoUseCase.execute(id, valorAnterior, valorNuevo, usuarioModificacion, "UPDATE");
        }

        entity.setIdCaso(dto.getIdCaso());
        entity.setIdCamposEtapa(dto.getIdCamposEtapa());
        entity.setValor(valorNuevo);
        entity.actualizar(usuarioModificacion);

        valorCampoEtapaRepository.save(entity);
    }
}