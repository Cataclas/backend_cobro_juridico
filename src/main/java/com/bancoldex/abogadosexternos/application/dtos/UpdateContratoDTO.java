package com.bancoldex.abogadosexternos.application.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO para actualizar un contrato.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public class UpdateContratoDTO {

    @NotBlank(message = "La clase de contrato es obligatoria")
    @Size(max = 50, message = "La clase de contrato no puede exceder 50 caracteres")
    private String claseContrato;

    @NotBlank(message = "El número de contrato es obligatorio")
    @Size(max = 50, message = "El número de contrato no puede exceder 50 caracteres")
    private String numContrato;

    @Size(max = 500, message = "La descripción no puede exceder 500 caracteres")
    private String descripcion;

    // Getters y Setters
    public String getClaseContrato() { return claseContrato; }
    public void setClaseContrato(String claseContrato) { this.claseContrato = claseContrato; }

    public String getNumContrato() { return numContrato; }
    public void setNumContrato(String numContrato) { this.numContrato = numContrato; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}