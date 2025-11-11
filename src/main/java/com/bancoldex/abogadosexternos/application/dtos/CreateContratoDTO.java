package com.bancoldex.abogadosexternos.application.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO para crear un contrato.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public class CreateContratoDTO {

    @NotBlank(message = "La clase de contrato es obligatoria")
    @Size(max = 50, message = "La clase de contrato no puede exceder 50 caracteres")
    private String claseContrato;

    @NotBlank(message = "El número de contrato es obligatorio")
    @Size(max = 50, message = "El número de contrato no puede exceder 50 caracteres")
    private String numContrato;



    // Getters y Setters
    public String getClaseContrato() { return claseContrato; }
    public void setClaseContrato(String claseContrato) { this.claseContrato = claseContrato; }

    public String getNumContrato() { return numContrato; }
    public void setNumContrato(String numContrato) { this.numContrato = numContrato; }


}