package com.bancoldex.abogadosexternos.application.dtos;

import java.time.LocalDate;

/**
 * DTO para AbogadoExterno.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public class AbogadoExternoDTO {
    
    private String idAbogadoExterno;
    private String tipoIdentificacion;
    private String numIdentificacion;
    private String idUsuario;
    private String genero;
    private String numTarjetaProfesional;
    private String idCiudad;
    private String telefono;
    private String direccion;
    private String idEmpresaAsesora;
    private String nombreCompleto;
    private String nombreEmpresa;
    private LocalDate fecCreacion;
    private String usuarioCreacion;
    private LocalDate fecModificacion;
    private String usuarioModificacion;
    private String activo;

    // Constructores
    public AbogadoExternoDTO() {}

    // Getters y Setters
    public String getIdAbogadoExterno() { return idAbogadoExterno; }
    public void setIdAbogadoExterno(String idAbogadoExterno) { this.idAbogadoExterno = idAbogadoExterno; }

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

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getNombreEmpresa() { return nombreEmpresa; }
    public void setNombreEmpresa(String nombreEmpresa) { this.nombreEmpresa = nombreEmpresa; }

    public LocalDate getFecCreacion() { return fecCreacion; }
    public void setFecCreacion(LocalDate fecCreacion) { this.fecCreacion = fecCreacion; }

    public String getUsuarioCreacion() { return usuarioCreacion; }
    public void setUsuarioCreacion(String usuarioCreacion) { this.usuarioCreacion = usuarioCreacion; }

    public LocalDate getFecModificacion() { return fecModificacion; }
    public void setFecModificacion(LocalDate fecModificacion) { this.fecModificacion = fecModificacion; }

    public String getUsuarioModificacion() { return usuarioModificacion; }
    public void setUsuarioModificacion(String usuarioModificacion) { this.usuarioModificacion = usuarioModificacion; }

    public String getActivo() { return activo; }
    public void setActivo(String activo) { this.activo = activo; }
}