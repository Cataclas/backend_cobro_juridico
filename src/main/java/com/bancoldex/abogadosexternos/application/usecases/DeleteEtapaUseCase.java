package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.Etapa;
import com.bancoldex.abogadosexternos.domain.repositories.EtapaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeleteEtapaUseCase {

    @Autowired
    private EtapaRepository etapaRepository;

    public void execute(String id, String usuarioModificacion) {
        Etapa etapa = etapaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Etapa no encontrada"));

        etapa.inactivar(usuarioModificacion);
        etapaRepository.save(etapa);
    }
}