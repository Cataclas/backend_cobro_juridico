package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.AvalistaDTO;
import com.bancoldex.abogadosexternos.domain.entities.Avalista;
import com.bancoldex.abogadosexternos.domain.repositories.AvalistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Caso de uso para obtener avalistas.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional(readOnly = true)
public class GetAvalistaUseCase {

    @Autowired
    private AvalistaRepository avalistaRepository;

    public Optional<AvalistaDTO> findById(String id) {
        return avalistaRepository.findById(id)
                .filter(Avalista::estaActivo)
                .map(this::mapToDTO);
    }

    public List<AvalistaDTO> findAll() {
        return avalistaRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public Page<AvalistaDTO> findAll(Pageable pageable) {
        return avalistaRepository.findAll(pageable)
                .map(this::mapToDTO);
    }

    public List<AvalistaDTO> findByTipoIdentificacion(String tipoIdentificacion) {
        return avalistaRepository.findByTipoIdentificacion(tipoIdentificacion).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public Optional<AvalistaDTO> findByNumIdentificacion(String numIdentificacion) {
        return avalistaRepository.findByNumIdentificacion(numIdentificacion)
                .filter(Avalista::estaActivo)
                .map(this::mapToDTO);
    }

    private AvalistaDTO mapToDTO(Avalista avalista) {
        AvalistaDTO dto = new AvalistaDTO();
        dto.setIdAvalista(avalista.getIdAvalista());
        dto.setTipoIdentificacion(avalista.getTipoIdentificacion());
        dto.setNumIdentificacion(avalista.getNumIdentificacion());
        dto.setNombreCompleto(avalista.getNombreCompleto());
        return dto;
    }
}