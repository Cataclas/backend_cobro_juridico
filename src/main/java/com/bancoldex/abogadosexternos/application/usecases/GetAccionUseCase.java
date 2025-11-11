package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.AccionDTO;
import com.bancoldex.abogadosexternos.domain.entities.Accion;
import com.bancoldex.abogadosexternos.domain.repositories.AccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GetAccionUseCase {

    @Autowired
    private AccionRepository accionRepository;

    public Optional<AccionDTO> findById(String id) {
        return accionRepository.findById(id)
                .filter(Accion::estaActivo)
                .map(this::convertToDTO);
    }

    public List<AccionDTO> findAll() {
        return accionRepository.findByActivo("S")
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Page<AccionDTO> findAll(Pageable pageable) {
        return accionRepository.findAll(pageable)
                .map(this::convertToDTO);
    }

    public List<AccionDTO> findByNombre(String nombre) {
        return accionRepository.findByNombreContaining(nombre)
                .stream()
                .filter(Accion::estaActivo)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private AccionDTO convertToDTO(Accion entity) {
        AccionDTO dto = new AccionDTO();
        dto.setIdAccion(entity.getIdAccion());
        dto.setNombreAccion(entity.getNombreAccion());
        dto.setFechaCreacion(entity.getFechaCreacion());
        dto.setUsuarioCreacion(entity.getUsuarioCreacion());
        dto.setFechaModificacion(entity.getFechaModificacion());
        dto.setUsuarioModificacion(entity.getUsuarioModificacion());
        dto.setActivo(entity.getActivo());
        return dto;
    }
}