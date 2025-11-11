package com.bancoldex.abogadosexternos.application.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateParametroDTO {
    
    @NotBlank(message = "La categoría es obligatoria")
    @Size(max = 50, message = "La categoría no puede exceder 50 caracteres")
    private String categoria;

    @NotBlank(message = "El nombre del parámetro es obligatorio")
    @Size(max = 100, message = "El nombre no puede exceder 100 caracteres")
    private String nombreParametro;

    @NotBlank(message = "El valor del parámetro es obligatorio")
    @Size(max = 100, message = "El valor no puede exceder 100 caracteres")
    private String valorParametro;

    @Size(max = 500, message = "La descripción no puede exceder 500 caracteres")
    private String descripcion;

    private String modificable = "S";

    // Getters y Setters
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getNombreParametro() { return nombreParametro; }
    public void setNombreParametro(String nombreParametro) { this.nombreParametro = nombreParametro; }

    public String getValorParametro() { return valorParametro; }
    public void setValorParametro(String valorParametro) { this.valorParametro = valorParametro; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getModificable() { return modificable; }
    public void setModificable(String modificable) { this.modificable = modificable; }
}