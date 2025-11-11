package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CampoDTO;
import com.bancoldex.abogadosexternos.domain.entities.Campo;
import com.bancoldex.abogadosexternos.domain.repositories.CampoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GetCampoUseCase {

    @Autowired
    private CampoRepository campoRepository;

    public Optional<CampoDTO> findById(String id) {
        return campoRepository.findById(id)
                .filter(Campo::estaActivo)
                .map(this::convertToDTO);
    }

    public List<CampoDTO> findAll() {
        return campoRepository.findByActivo("S")
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Page<CampoDTO> findAll(Pageable pageable) {
        return campoRepository.findAll(pageable)
                .map(this::convertToDTO);
    }

    public List<CampoDTO> findByTipoDato(String tipoDato) {
        return campoRepository.findByTipoDato(tipoDato)
                .stream()
                .filter(Campo::estaActivo)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private CampoDTO convertToDTO(Campo campo) {
        CampoDTO dto = new CampoDTO();
        dto.setIdCampo(campo.getIdCampo());
        dto.setNombreCampo(campo.getNombreCampo());
        dto.setTipoDato(campo.getTipoDato());
        dto.setLongitudMaxima(campo.getLongitudMaxima());
        dto.setValoresPermitidos(campo.getValoresPermitidos());
        dto.setFechaCreacion(campo.getFechaCreacion());
        dto.setUsuarioCreacion(campo.getUsuarioCreacion());
        dto.setFechaModificacion(campo.getFechaModificacion());
        dto.setUsuarioModificacion(campo.getUsuarioModificacion());
        dto.setActivo(campo.getActivo());
        return dto;
    }
}