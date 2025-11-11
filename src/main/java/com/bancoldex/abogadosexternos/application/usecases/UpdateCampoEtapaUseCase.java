package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CampoEtapaDTO;
import com.bancoldex.abogadosexternos.domain.entities.CampoEtapa;
import com.bancoldex.abogadosexternos.domain.repositories.CampoEtapaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UpdateCampoEtapaUseCase {

    @Autowired
    private CampoEtapaRepository campoEtapaRepository;

    public void execute(String id, CampoEtapaDTO dto, String usuarioModificacion) {
        CampoEtapa entity = campoEtapaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("CampoEtapa no encontrado"));

        entity.setIdCampo(dto.getIdCampo());
        entity.setIdEtapasTipoProceso(dto.getIdEtapasTipoProceso());
        entity.setObligatorio(dto.getObligatorio());
        entity.setOrden(dto.getOrden());
        entity.setIdRolResponsable(dto.getIdRolResponsable());
        entity.setTamanioInput(dto.getTamanioInput());
        entity.actualizar(usuarioModificacion);

        campoEtapaRepository.save(entity);
    }
}