package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CampoDTO;
import com.bancoldex.abogadosexternos.domain.entities.Campo;
import com.bancoldex.abogadosexternos.domain.repositories.CampoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UpdateCampoUseCase {

    @Autowired
    private CampoRepository campoRepository;

    public void execute(String id, CampoDTO campoDTO, String usuarioModificacion) {
        Campo campo = campoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Campo no encontrado"));

        campo.setNombreCampo(campoDTO.getNombreCampo());
        campo.setTipoDato(campoDTO.getTipoDato());
        campo.setLongitudMaxima(campoDTO.getLongitudMaxima());
        campo.setValoresPermitidos(campoDTO.getValoresPermitidos());
        campo.actualizar(usuarioModificacion);

        campoRepository.save(campo);
    }
}