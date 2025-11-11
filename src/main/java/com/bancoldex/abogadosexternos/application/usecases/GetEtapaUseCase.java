package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.EtapaDTO;
import com.bancoldex.abogadosexternos.domain.entities.Etapa;
import com.bancoldex.abogadosexternos.domain.repositories.EtapaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GetEtapaUseCase {

    @Autowired
    private EtapaRepository etapaRepository;

    public Optional<EtapaDTO> findById(String id) {
        return etapaRepository.findById(id)
                .filter(Etapa::estaActivo)
                .map(this::convertToDTO);
    }

    public List<EtapaDTO> findAll() {
        return etapaRepository.findByActivo("S")
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Page<EtapaDTO> findAll(Pageable pageable) {
        return etapaRepository.findAll(pageable)
                .map(this::convertToDTO);
    }

    private EtapaDTO convertToDTO(Etapa etapa) {
        EtapaDTO dto = new EtapaDTO();
        dto.setIdEtapa(etapa.getIdEtapa());
        dto.setNombreEtapa(etapa.getNombreEtapa());

        dto.setFechaCreacion(etapa.getFechaCreacion());
        dto.setUsuarioCreacion(etapa.getUsuarioCreacion());
        dto.setFechaModificacion(etapa.getFechaModificacion());
        dto.setUsuarioModificacion(etapa.getUsuarioModificacion());
        dto.setActivo(etapa.getActivo());
        return dto;
    }
}