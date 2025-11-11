package com.bancoldex.abogadosexternos.application.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO para crear AbogadoExterno.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public class CreateAbogadoExternoDTO {
    
    @NotBlank(message = "El tipo de identificación es obligatorio")
    @Size(max = 10, message = "El tipo de identificación no puede exceder 10 caracteres")
    private String tipoIdentificacion;

    @NotBlank(message = "El número de identificación es obligatorio")
    @Size(max = 20, message = "El número de identificación no puede exceder 20 caracteres")
    private String numIdentificacion;

    @NotBlank(message = "El ID de usuario es obligatorio")
    @Size(max = 36, message = "El ID de usuario no puede exceder 36 caracteres")
    private String idUsuario;

    @Size(max = 1, message = "El género debe ser un solo carácter")
    private String genero;

    @Size(max = 50, message = "El número de tarjeta profesional no puede exceder 50 caracteres")
    private String numTarjetaProfesional;

    @Size(max = 36, message = "El ID de ciudad no puede exceder 36 caracteres")
    private String idCiudad;

    @Size(max = 20, message = "El teléfono no puede exceder 20 caracteres")
    private String telefono;

    @Size(max = 255, message = "La dirección no puede exceder 255 caracteres")
    private String direccion;

    @NotBlank(message = "El ID de empresa asesora es obligatorio")
    @Size(max = 36, message = "El ID de empresa asesora no puede exceder 36 caracteres")
    private String idEmpresaAsesora;

    // Constructores
    public CreateAbogadoExternoDTO() {}

    // Getters y Setters
    public String getTipoIdentificacion() { return tipoIdentificacion; }
    public void setTipoIdentificacion(String tipoIdentificacion) { this.tipoIdentificacion = tipoIdentificacion; }

    public String getNumIdentificacion() { return numIdentificacion; }
    public void setNumIdentificacion(String numIdentificacion) { this.numIdentificacion = numIdentificacion; }

    public String getIdUsuario() { return idUsuario; }
    public void setIdUsuario(String idUsuario) { this.idUsuario = idUsuario; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public String getNumTarjetaProfesional() { return numTarjetaProfesional; }
    public void setNumTarjetaProfesional(String numTarjetaProfesional) { this.numTarjetaProfesional = numTarjetaProfesional; }

    public String getIdCiudad() { return idCiudad; }
    public void setIdCiudad(String idCiudad) { this.idCiudad = idCiudad; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getIdEmpresaAsesora() { return idEmpresaAsesora; }
    public void setIdEmpresaAsesora(String idEmpresaAsesora) { this.idEmpresaAsesora = idEmpresaAsesora; }
}