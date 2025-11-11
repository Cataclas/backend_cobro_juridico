package com.bancoldex.abogadosexternos.application.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateJuzgadoDTO {
    
    @NotBlank(message = "El nombre del juzgado es obligatorio")
    @Size(max = 255, message = "El nombre del juzgado no puede exceder 255 caracteres")
    private String nombreJuzgado;

    @NotBlank(message = "El ID de la ciudad es obligatorio")
    private String idCiudad;

    // Getters y Setters
    public String getNombreJuzgado() { return nombreJuzgado; }
    public void setNombreJuzgado(String nombreJuzgado) { this.nombreJuzgado = nombreJuzgado; }

    public String getIdCiudad() { return idCiudad; }
    public void setIdCiudad(String idCiudad) { this.idCiudad = idCiudad; }
}