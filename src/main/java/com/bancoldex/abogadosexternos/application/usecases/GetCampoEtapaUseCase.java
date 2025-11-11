package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CampoEtapaDTO;
import com.bancoldex.abogadosexternos.domain.entities.CampoEtapa;
import com.bancoldex.abogadosexternos.domain.repositories.CampoEtapaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GetCampoEtapaUseCase {

    @Autowired
    private CampoEtapaRepository campoEtapaRepository;

    public Optional<CampoEtapaDTO> findById(String id) {
        return campoEtapaRepository.findById(id)
                .filter(CampoEtapa::estaActivo)
                .map(this::convertToDTO);
    }

    public List<CampoEtapaDTO> findAll() {
        return campoEtapaRepository.findByActivo("S")
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Page<CampoEtapaDTO> findAll(Pageable pageable) {
        return campoEtapaRepository.findAll(pageable)
                .map(this::convertToDTO);
    }

    public List<CampoEtapaDTO> findByEtapaTipoProceso(String idEtapasTipoProceso) {
        return campoEtapaRepository.findByIdEtapasTipoProceso(idEtapasTipoProceso)
                .stream()
                .filter(CampoEtapa::estaActivo)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private CampoEtapaDTO convertToDTO(CampoEtapa entity) {
        CampoEtapaDTO dto = new CampoEtapaDTO();
        dto.setIdCampoEtapa(entity.getIdCampoEtapa());
        dto.setIdCampo(entity.getIdCampo());
        dto.setIdEtapasTipoProceso(entity.getIdEtapasTipoProceso());
        dto.setObligatorio(entity.getObligatorio());
        dto.setOrden(entity.getOrden());
        dto.setIdRolResponsable(entity.getIdRolResponsable());
        dto.setTamanioInput(entity.getTamanioInput());
        dto.setFechaCreacion(entity.getFechaCreacion());
        dto.setUsuarioCreacion(entity.getUsuarioCreacion());
        dto.setFechaModificacion(entity.getFechaModificacion());
        dto.setUsuarioModificacion(entity.getUsuarioModificacion());
        dto.setActivo(entity.getActivo());
        return dto;
    }
}