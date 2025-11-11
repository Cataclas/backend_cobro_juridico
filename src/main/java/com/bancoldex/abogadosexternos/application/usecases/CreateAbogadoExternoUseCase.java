package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.AbogadoExternoDTO;
import com.bancoldex.abogadosexternos.application.dtos.CreateAbogadoExternoDTO;
import com.bancoldex.abogadosexternos.domain.entities.AbogadoExterno;
import com.bancoldex.abogadosexternos.domain.repositories.AbogadoExternoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * Caso de uso para crear AbogadoExterno.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
public class CreateAbogadoExternoUseCase {

    private final AbogadoExternoRepository repository;

    @Autowired
    public CreateAbogadoExternoUseCase(AbogadoExternoRepository repository) {
        this.repository = repository;
    }

    public AbogadoExternoDTO execute(CreateAbogadoExternoDTO dto, String usuarioCreacion) {
        // Validar que no exista el número de identificación
        if (repository.existsByNumIdentificacion(dto.getNumIdentificacion())) {
            throw new IllegalArgumentException("Ya existe un abogado con este número de identificación");
        }

        // Validar que no exista el número de tarjeta profesional
        if (repository.existsByNumTarjetaProfesional(dto.getNumTarjetaProfesional())) {
            throw new IllegalArgumentException("Ya existe un abogado con este número de tarjeta profesional");
        }

        // Crear entidad
        AbogadoExterno abogado = new AbogadoExterno(
            UUID.randomUUID().toString(),
            dto.getTipoIdentificacion(),
            dto.getNumIdentificacion(),
            dto.getIdUsuario(),
            dto.getIdEmpresaAsesora(),
            usuarioCreacion
        );

        // Asignar campos opcionales
        abogado.setGenero(dto.getGenero());
        abogado.setNumTarjetaProfesional(dto.getNumTarjetaProfesional());
        abogado.setIdCiudad(dto.getIdCiudad());
        abogado.setTelefono(dto.getTelefono());
        abogado.setDireccion(dto.getDireccion());

        // Guardar
        AbogadoExterno savedAbogado = repository.save(abogado);

        // Convertir a DTO
        return convertToDTO(savedAbogado);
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