package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.EtapaCasoDTO;
import com.bancoldex.abogadosexternos.domain.entities.EtapaCaso;
import com.bancoldex.abogadosexternos.domain.repositories.EtapaCasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GetEtapaCasoUseCase {

    @Autowired
    private EtapaCasoRepository etapaCasoRepository;

    public Optional<EtapaCasoDTO> findById(String id) {
        return etapaCasoRepository.findById(id)
                .filter(EtapaCaso::estaActivo)
                .map(this::convertToDTO);
    }

    public List<EtapaCasoDTO> findAll() {
        return etapaCasoRepository.findByActivo("S")
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Page<EtapaCasoDTO> findAll(Pageable pageable) {
        return etapaCasoRepository.findAll(pageable)
                .map(this::convertToDTO);
    }

    public List<EtapaCasoDTO> findByCaso(String idCaso) {
        return etapaCasoRepository.findByIdCaso(idCaso)
                .stream()
                .filter(EtapaCaso::estaActivo)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<EtapaCasoDTO> findByEstado(String estado) {
        return etapaCasoRepository.findByEstado(estado)
                .stream()
                .filter(EtapaCaso::estaActivo)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private EtapaCasoDTO convertToDTO(EtapaCaso entity) {
        EtapaCasoDTO dto = new EtapaCasoDTO();
        dto.setIdEtapaCaso(entity.getIdEtapaCaso());
        dto.setIdEtapasTipoProceso(entity.getIdEtapasTipoProceso());
        dto.setIdCaso(entity.getIdCaso());
        dto.setFechaInicio(entity.getFechaInicio());
        dto.setFechaFin(entity.getFechaFin());
        dto.setFechaVencimiento(entity.getFechaVencimiento());
        dto.setEstado(entity.getEstado());
        dto.setObservacion(entity.getObservacion());
        dto.setFechaCreacion(entity.getFechaCreacion());
        dto.setUsuarioCreacion(entity.getUsuarioCreacion());
        dto.setFechaModificacion(entity.getFechaModificacion());
        dto.setUsuarioModificacion(entity.getUsuarioModificacion());
        dto.setActivo(entity.getActivo());
        return dto;
    }
}