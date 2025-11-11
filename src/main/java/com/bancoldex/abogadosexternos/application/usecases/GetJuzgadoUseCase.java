package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.JuzgadoDTO;
import com.bancoldex.abogadosexternos.domain.entities.Juzgado;
import com.bancoldex.abogadosexternos.domain.repositories.JuzgadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GetJuzgadoUseCase {

    @Autowired
    private JuzgadoRepository juzgadoRepository;

    public Optional<JuzgadoDTO> findById(String id) {
        return juzgadoRepository.findById(id)
                .filter(Juzgado::estaActivo)
                .map(this::convertToDTO);
    }

    public List<JuzgadoDTO> findAll() {
        return juzgadoRepository.findByActivo("S")
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Page<JuzgadoDTO> findAll(Pageable pageable) {
        return juzgadoRepository.findAll(pageable)
                .map(this::convertToDTO);
    }

    public List<JuzgadoDTO> findByCiudad(String idCiudad) {
        return juzgadoRepository.findByIdCiudad(idCiudad)
                .stream()
                .filter(Juzgado::estaActivo)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<JuzgadoDTO> findByNombre(String nombre) {
        return juzgadoRepository.findByNombreContaining(nombre)
                .stream()
                .filter(Juzgado::estaActivo)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private JuzgadoDTO convertToDTO(Juzgado entity) {
        JuzgadoDTO dto = new JuzgadoDTO();
        dto.setIdJuzgado(entity.getIdJuzgado());
        dto.setNombreJuzgado(entity.getNombreJuzgado());
        dto.setIdCiudad(entity.getIdCiudad());
        dto.setFechaCreacion(entity.getFechaCreacion());
        dto.setUsuarioCreacion(entity.getUsuarioCreacion());
        dto.setFechaModificacion(entity.getFechaModificacion());
        dto.setUsuarioModificacion(entity.getUsuarioModificacion());
        dto.setActivo(entity.getActivo());
        return dto;
    }
}