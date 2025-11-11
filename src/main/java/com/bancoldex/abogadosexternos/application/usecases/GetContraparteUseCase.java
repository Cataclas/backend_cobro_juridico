package com.bancoldex.abogadosexternos.application.usecases;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bancoldex.abogadosexternos.application.dtos.ContraparteDTO;
import com.bancoldex.abogadosexternos.domain.entities.Contraparte;
import com.bancoldex.abogadosexternos.domain.repositories.ContraparteRepository;

/**
 * Caso de uso para obtener contrapartes.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional(readOnly = true)
public class GetContraparteUseCase {

    @Autowired
    private ContraparteRepository contraparteRepository;

    public Optional<ContraparteDTO> findById(String id) {
        return contraparteRepository.findById(id)
                .filter(Contraparte::estaActivo)
                .map(this::mapToDTO);
    }

    public List<ContraparteDTO> findAll() {
        return contraparteRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public Page<ContraparteDTO> findAll(Pageable pageable) {
        return contraparteRepository.findAll(pageable)
                .map(this::mapToDTO);
    }

    public List<ContraparteDTO> findByTipoIdentificacion(String tipoIdentificacion) {
        return contraparteRepository.findByTipoIdentificacion(tipoIdentificacion).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public Optional<ContraparteDTO> findByNumIdentificacion(String numIdentificacion) {
        return contraparteRepository.findByNumIdentificacion(numIdentificacion)
                .filter(Contraparte::estaActivo)
                .map(this::mapToDTO);
    }

    private ContraparteDTO mapToDTO(Contraparte contraparte) {
        ContraparteDTO dto = new ContraparteDTO();
        dto.setIdContraparte(contraparte.getIdContraparte());
        dto.setTipoIdentificacion(contraparte.getTipoIdentificacion());
        dto.setNumIdentificacion(contraparte.getNumIdentificacion());
        dto.setRazonSocial(contraparte.getRazonSocial());
        dto.setNombreCompleto(contraparte.getNombreCompleto());
        return dto;
    }
}