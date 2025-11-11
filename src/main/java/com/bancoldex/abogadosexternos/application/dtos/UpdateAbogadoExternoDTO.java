package com.bancoldex.abogadosexternos.application.dtos;

import jakarta.validation.constraints.Size;

/**
 * DTO para actualizar AbogadoExterno.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public class UpdateAbogadoExternoDTO {
    
    @Size(max = 10, message = "El género no puede exceder 10 caracteres")
    private String genero;

    @Size(max = 36, message = "El ID de ciudad no puede exceder 36 caracteres")
    private String idCiudad;

    @Size(max = 20, message = "El teléfono no puede exceder 20 caracteres")
    private String telefono;

    @Size(max = 200, message = "La dirección no puede exceder 200 caracteres")
    private String direccion;

    // Constructores
    public UpdateAbogadoExternoDTO() {}

    // Getters y Setters
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public String getIdCiudad() { return idCiudad; }
    public void setIdCiudad(String idCiudad) { this.idCiudad = idCiudad; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
}