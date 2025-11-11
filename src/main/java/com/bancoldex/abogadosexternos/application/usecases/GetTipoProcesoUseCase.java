package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.TipoProcesoDTO;
import com.bancoldex.abogadosexternos.domain.entities.TipoProceso;
import com.bancoldex.abogadosexternos.domain.repositories.TipoProcesoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GetTipoProcesoUseCase {

    @Autowired
    private TipoProcesoRepository tipoProcesoRepository;

    public Optional<TipoProcesoDTO> findById(String id) {
        return tipoProcesoRepository.findById(id)
                .filter(TipoProceso::estaActivo)
                .map(this::convertToDTO);
    }

    public List<TipoProcesoDTO> findAll() {
        return tipoProcesoRepository.findByActivo("S")
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Page<TipoProcesoDTO> findAll(Pageable pageable) {
        return tipoProcesoRepository.findAll(pageable)
                .map(this::convertToDTO);
    }

    private TipoProcesoDTO convertToDTO(TipoProceso tipoProceso) {
        TipoProcesoDTO dto = new TipoProcesoDTO();
        dto.setIdTipoProceso(tipoProceso.getIdTipoProceso());
        dto.setNombreTipoProceso(tipoProceso.getNombreTipoProceso());
        dto.setDescripcion(tipoProceso.getDescripcion());
        dto.setFechaCreacion(tipoProceso.getFechaCreacion());
        dto.setUsuarioCreacion(tipoProceso.getUsuarioCreacion());
        dto.setFechaModificacion(tipoProceso.getFechaModificacion());
        dto.setUsuarioModificacion(tipoProceso.getUsuarioModificacion());
        dto.setActivo(tipoProceso.getActivo());
        return dto;
    }
}