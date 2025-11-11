package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.ValorCampoEtapaDTO;
import com.bancoldex.abogadosexternos.domain.entities.ValorCampoEtapa;
import com.bancoldex.abogadosexternos.domain.repositories.ValorCampoEtapaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GetValorCampoEtapaUseCase {

    @Autowired
    private ValorCampoEtapaRepository valorCampoEtapaRepository;

    public Optional<ValorCampoEtapaDTO> findById(String id) {
        return valorCampoEtapaRepository.findById(id)
                .filter(ValorCampoEtapa::estaActivo)
                .map(this::convertToDTO);
    }

    public List<ValorCampoEtapaDTO> findAll() {
        return valorCampoEtapaRepository.findByActivo("S")
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Page<ValorCampoEtapaDTO> findAll(Pageable pageable) {
        return valorCampoEtapaRepository.findAll(pageable)
                .map(this::convertToDTO);
    }

    public List<ValorCampoEtapaDTO> findByCaso(String idCaso) {
        return valorCampoEtapaRepository.findByIdCaso(idCaso)
                .stream()
                .filter(ValorCampoEtapa::estaActivo)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private ValorCampoEtapaDTO convertToDTO(ValorCampoEtapa entity) {
        ValorCampoEtapaDTO dto = new ValorCampoEtapaDTO();
        dto.setIdValor(entity.getIdValor());
        dto.setIdCaso(entity.getIdCaso());
        dto.setIdCamposEtapa(entity.getIdCamposEtapa());
        dto.setValor(entity.getValor());
        dto.setFechaCreacion(entity.getFechaCreacion());
        dto.setUsuarioCreacion(entity.getUsuarioCreacion());
        dto.setFechaModificacion(entity.getFechaModificacion());
        dto.setUsuarioModificacion(entity.getUsuarioModificacion());
        dto.setActivo(entity.getActivo());
        return dto;
    }
}