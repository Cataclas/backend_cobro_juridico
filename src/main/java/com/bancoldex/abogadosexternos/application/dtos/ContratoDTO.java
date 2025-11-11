package com.bancoldex.abogadosexternos.application.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * DTO para Contrato.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public class ContratoDTO {

    private String idContrato;

    @NotBlank(message = "La clase de contrato es obligatoria")
    @Size(max = 50, message = "La clase de contrato no puede exceder 50 caracteres")
    private String claseContrato;

    @NotBlank(message = "El número de contrato es obligatorio")
    @Size(max = 50, message = "El número de contrato no puede exceder 50 caracteres")
    private String numContrato;

    // Campos de auditoría
    private LocalDate fechaCreacion;
    private String usuarioCreacion;
    private LocalDate fechaModificacion;
    private String usuarioModificacion;
    private String activo;

    // Getters y Setters
    public String getIdContrato() { return idContrato; }
    public void setIdContrato(String idContrato) { this.idContrato = idContrato; }

    public String getClaseContrato() { return claseContrato; }
    public void setClaseContrato(String claseContrato) { this.claseContrato = claseContrato; }

    public String getNumContrato() { return numContrato; }
    public void setNumContrato(String numContrato) { this.numContrato = numContrato; }

    public LocalDate getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDate fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public String getUsuarioCreacion() { return usuarioCreacion; }
    public void setUsuarioCreacion(String usuarioCreacion) { this.usuarioCreacion = usuarioCreacion; }

    public LocalDate getFechaModificacion() { return fechaModificacion; }
    public void setFechaModificacion(LocalDate fechaModificacion) { this.fechaModificacion = fechaModificacion; }

    public String getUsuarioModificacion() { return usuarioModificacion; }
    public void setUsuarioModificacion(String usuarioModificacion) { this.usuarioModificacion = usuarioModificacion; }

    public String getActivo() { return activo; }
    public void setActivo(String activo) { this.activo = activo; }
}