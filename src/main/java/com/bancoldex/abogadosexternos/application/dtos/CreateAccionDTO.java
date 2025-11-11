package com.bancoldex.abogadosexternos.application.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateAccionDTO {
    
    @NotBlank(message = "El nombre de la acción es obligatorio")
    @Size(max = 255, message = "El nombre de la acción no puede exceder 255 caracteres")
    private String nombreAccion;

    // Getters y Setters
    public String getNombreAccion() { return nombreAccion; }
    public void setNombreAccion(String nombreAccion) { this.nombreAccion = nombreAccion; }
}