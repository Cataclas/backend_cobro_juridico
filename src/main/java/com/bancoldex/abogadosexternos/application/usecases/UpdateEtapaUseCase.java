package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.EtapaDTO;
import com.bancoldex.abogadosexternos.domain.entities.Etapa;
import com.bancoldex.abogadosexternos.domain.repositories.EtapaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UpdateEtapaUseCase {

    @Autowired
    private EtapaRepository etapaRepository;

    public void execute(String id, EtapaDTO etapaDTO, String usuarioModificacion) {
        Etapa etapa = etapaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Etapa no encontrada"));

        etapa.setNombreEtapa(etapaDTO.getNombreEtapa());
        etapa.actualizar(usuarioModificacion);

        etapaRepository.save(etapa);
    }
}