package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.EmpresaAsesoraDTO;
import com.bancoldex.abogadosexternos.domain.entities.EmpresaAsesora;
import com.bancoldex.abogadosexternos.domain.repositories.EmpresaAsesoraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GetEmpresaAsesoraUseCase {

    @Autowired
    private EmpresaAsesoraRepository empresaAsesoraRepository;

    public Optional<EmpresaAsesoraDTO> findById(String id) {
        return empresaAsesoraRepository.findById(id)
                .filter(EmpresaAsesora::estaActivo)
                .map(this::convertToDTO);
    }

    public List<EmpresaAsesoraDTO> findAll() {
        return empresaAsesoraRepository.findByActivo("S")
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Page<EmpresaAsesoraDTO> findAll(Pageable pageable) {
        return empresaAsesoraRepository.findAll(pageable)
                .map(this::convertToDTO);
    }

    public List<EmpresaAsesoraDTO> findByRazonSocial(String razonSocial) {
        return empresaAsesoraRepository.findByRazonSocialContaining(razonSocial)
                .stream()
                .filter(EmpresaAsesora::estaActivo)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private EmpresaAsesoraDTO convertToDTO(EmpresaAsesora entity) {
        EmpresaAsesoraDTO dto = new EmpresaAsesoraDTO();
        dto.setIdEmpresaAsesora(entity.getIdEmpresaAsesora());
        dto.setTipoIdentificacion(entity.getTipoIdentificacion());
        dto.setNumIdentificacion(entity.getNumIdentificacion());
        dto.setRazonSocial(entity.getRazonSocial());
        dto.setFechaCreacion(entity.getFechaCreacion());
        dto.setUsuarioCreacion(entity.getUsuarioCreacion());
        dto.setFechaModificacion(entity.getFechaModificacion());
        dto.setUsuarioModificacion(entity.getUsuarioModificacion());
        dto.setActivo(entity.getActivo());
        return dto;
    }
}