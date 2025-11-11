package com.bancoldex.abogadosexternos.application.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO para actualizar ContratoCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public class UpdateContratoCasoDTO {

    @NotBlank(message = "El ID del contrato es obligatorio")
    @Size(max = 36, message = "El ID del contrato no puede exceder 36 caracteres")
    private String idContrato;

    @NotBlank(message = "El ID del caso es obligatorio")
    @Size(max = 36, message = "El ID del caso no puede exceder 36 caracteres")
    private String idCaso;

    // Getters y Setters
    public String getIdContrato() { return idContrato; }
    public void setIdContrato(String idContrato) { this.idContrato = idContrato; }

    public String getIdCaso() { return idCaso; }
    public void setIdCaso(String idCaso) { this.idCaso = idCaso; }
}