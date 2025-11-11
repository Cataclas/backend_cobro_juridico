package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.EtapaTipoProcesoDTO;
import com.bancoldex.abogadosexternos.domain.entities.EtapaTipoProceso;
import com.bancoldex.abogadosexternos.domain.repositories.EtapaTipoProcesoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GetEtapaTipoProcesoUseCase {

    @Autowired
    private EtapaTipoProcesoRepository etapaTipoProcesoRepository;

    public Optional<EtapaTipoProcesoDTO> findById(String id) {
        return etapaTipoProcesoRepository.findById(id)
                .filter(EtapaTipoProceso::estaActivo)
                .map(this::convertToDTO);
    }

    public List<EtapaTipoProcesoDTO> findAll() {
        return etapaTipoProcesoRepository.findByActivo("S")
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Page<EtapaTipoProcesoDTO> findAll(Pageable pageable) {
        return etapaTipoProcesoRepository.findAll(pageable)
                .map(this::convertToDTO);
    }

    public List<EtapaTipoProcesoDTO> findByTipoProceso(String idTipoProceso) {
        return etapaTipoProcesoRepository.findByIdTipoProceso(idTipoProceso)
                .stream()
                .filter(EtapaTipoProceso::estaActivo)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private EtapaTipoProcesoDTO convertToDTO(EtapaTipoProceso entity) {
        EtapaTipoProcesoDTO dto = new EtapaTipoProcesoDTO();
        dto.setIdEtapasTipoProceso(entity.getIdEtapasTipoProceso());
        dto.setIdEtapa(entity.getIdEtapa());
        dto.setIdTipoProceso(entity.getIdTipoProceso());
        dto.setOrden(entity.getOrden());
        dto.setDuracionDias(entity.getDuracionDias());

        dto.setFechaCreacion(entity.getFechaCreacion());
        dto.setUsuarioCreacion(entity.getUsuarioCreacion());
        dto.setFechaModificacion(entity.getFechaModificacion());
        dto.setUsuarioModificacion(entity.getUsuarioModificacion());
        dto.setActivo(entity.getActivo());
        return dto;
    }
}