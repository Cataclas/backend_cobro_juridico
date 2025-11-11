package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.ParametroDTO;
import com.bancoldex.abogadosexternos.domain.entities.Parametro;
import com.bancoldex.abogadosexternos.domain.repositories.ParametroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GetParametroUseCase {

    @Autowired
    private ParametroRepository parametroRepository;

    public Optional<ParametroDTO> findById(String id) {
        return parametroRepository.findById(id)
                .filter(Parametro::estaActivo)
                .map(this::convertToDTO);
    }

    public List<ParametroDTO> findAll() {
        return parametroRepository.findByActivo("S")
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Page<ParametroDTO> findAll(Pageable pageable) {
        return parametroRepository.findAll(pageable)
                .map(this::convertToDTO);
    }

    public List<ParametroDTO> findByCategoria(String categoria) {
        return parametroRepository.findByCategoria(categoria)
                .stream()
                .filter(Parametro::estaActivo)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private ParametroDTO convertToDTO(Parametro parametro) {
        ParametroDTO dto = new ParametroDTO();
        dto.setIdParametro(parametro.getIdParametro());
        dto.setCategoria(parametro.getCategoria());
        dto.setNombreParametro(parametro.getNombreParametro());
        dto.setValorParametro(parametro.getValorParametro());
        dto.setDescripcion(parametro.getDescripcion());
        dto.setModificable(parametro.getModificable());
        dto.setFechaCreacion(parametro.getFechaCreacion());
        dto.setUsuarioCreacion(parametro.getUsuarioCreacion());
        dto.setFechaModificacion(parametro.getFechaModificacion());
        dto.setUsuarioModificacion(parametro.getUsuarioModificacion());
        dto.setActivo(parametro.getActivo());
        return dto;
    }
}