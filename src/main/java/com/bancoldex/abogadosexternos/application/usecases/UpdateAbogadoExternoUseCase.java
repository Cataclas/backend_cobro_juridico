package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.AbogadoExternoDTO;
import com.bancoldex.abogadosexternos.application.dtos.UpdateAbogadoExternoDTO;

import com.bancoldex.abogadosexternos.domain.entities.AbogadoExterno;
import com.bancoldex.abogadosexternos.domain.repositories.AbogadoExternoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Caso de uso para actualizar AbogadoExterno.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
public class UpdateAbogadoExternoUseCase {

    private final AbogadoExternoRepository repository;

    @Autowired
    public UpdateAbogadoExternoUseCase(AbogadoExternoRepository repository) {
        this.repository = repository;
    }

    public AbogadoExternoDTO execute(String id, UpdateAbogadoExternoDTO dto, String usuarioModificacion) {
        AbogadoExterno abogado = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Abogado externo no encontrado"));

        // Actualizar campos modificables
        if (dto.getGenero() != null) {
            abogado.setGenero(dto.getGenero());
        }
        if (dto.getIdCiudad() != null) {
            abogado.setIdCiudad(dto.getIdCiudad());
        }
        if (dto.getTelefono() != null) {
            abogado.setTelefono(dto.getTelefono());
        }
        if (dto.getDireccion() != null) {
            abogado.setDireccion(dto.getDireccion());
        }

        // Marcar como modificado
        abogado.marcarComoModificado(usuarioModificacion);

        // Guardar
        AbogadoExterno updatedAbogado = repository.save(abogado);

        // Convertir a DTO
        return convertToDTO(updatedAbogado);
    }

    private AbogadoExternoDTO convertToDTO(AbogadoExterno abogado) {
        AbogadoExternoDTO dto = new AbogadoExternoDTO();
        dto.setIdAbogadoExterno(abogado.getIdAbogadoExterno());
        dto.setTipoIdentificacion(abogado.getTipoIdentificacion());
        dto.setNumIdentificacion(abogado.getNumIdentificacion());
        dto.setIdUsuario(abogado.getIdUsuario());
        dto.setGenero(abogado.getGenero());
        dto.setNumTarjetaProfesional(abogado.getNumTarjetaProfesional());
        dto.setIdCiudad(abogado.getIdCiudad());
        dto.setTelefono(abogado.getTelefono());
        dto.setDireccion(abogado.getDireccion());
        dto.setIdEmpresaAsesora(abogado.getIdEmpresaAsesora());
        dto.setFecCreacion(abogado.getFecCreacion());
        dto.setUsuarioCreacion(abogado.getUsuarioCreacion());
        dto.setFecModificacion(abogado.getFecModificacion());
        dto.setUsuarioModificacion(abogado.getUsuarioModificacion());
        dto.setActivo(abogado.getActivo());
        return dto;
    }
}