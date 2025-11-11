package com.bancoldex.abogadosexternos.application.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateTipoProcesoDTO {
    
    @NotBlank(message = "El nombre del tipo de proceso es obligatorio")
    @Size(max = 100, message = "El nombre no puede exceder 100 caracteres")
    private String nombreTipoProceso;

    @Size(max = 500, message = "La descripción no puede exceder 500 caracteres")
    private String descripcion;

    // Getters y Setters
    public String getNombreTipoProceso() { return nombreTipoProceso; }
    public void setNombreTipoProceso(String nombreTipoProceso) { this.nombreTipoProceso = nombreTipoProceso; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}