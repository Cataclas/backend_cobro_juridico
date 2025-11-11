package com.bancoldex.abogadosexternos.domain.entities;

public class AbogadoExternoConUsuario {
    private String idAbogadoExterno;
    private String numIdentificacion;
    private String genero;
    private String telefono;
    private String direccion;
    private String idCiudad;
    private String nombreCompleto;
    private String email;

    public AbogadoExternoConUsuario() {}

    public AbogadoExternoConUsuario(String idAbogadoExterno, String numIdentificacion, String genero, 
                                   String telefono, String direccion, String idCiudad, 
                                   String nombreCompleto, String email) {
        this.idAbogadoExterno = idAbogadoExterno;
        this.numIdentificacion = numIdentificacion;
        this.genero = genero;
        this.telefono = telefono;
        this.direccion = direccion;
        this.idCiudad = idCiudad;
        this.nombreCompleto = nombreCompleto;
        this.email = email;
    }

    // Getters y Setters
    public String getIdAbogadoExterno() { return idAbogadoExterno; }
    public void setIdAbogadoExterno(String idAbogadoExterno) { this.idAbogadoExterno = idAbogadoExterno; }

    public String getNumIdentificacion() { return numIdentificacion; }
    public void setNumIdentificacion(String numIdentificacion) { this.numIdentificacion = numIdentificacion; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getIdCiudad() { return idCiudad; }
    public void setIdCiudad(String idCiudad) { this.idCiudad = idCiudad; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}