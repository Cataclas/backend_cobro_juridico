package com.bancoldex.abogadosexternos.application.dtos;

import java.time.LocalDate;

public class ParametroDTO {
    private String idParametro;
    private String categoria;
    private String nombreParametro;
    private String valorParametro;
    private String descripcion;
    private String modificable;
    private LocalDate fechaCreacion;
    private String usuarioCreacion;
    private LocalDate fechaModificacion;
    private String usuarioModificacion;
    private String activo;

    // Getters y Setters
    public String getIdParametro() { return idParametro; }
    public void setIdParametro(String idParametro) { this.idParametro = idParametro; }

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

    public LocalDate getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDate fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public String getUsuarioCreacion() { return usuarioCreacion; }
    public void setUsuarioCreacion(String usuarioCreacion) { this.usuarioCreacion = usuarioCreacion; }

    public LocalDate getFechaModificacion() { return fechaModificacion; }
    public void setFechaModificacion(LocalDate fechaModificacion) { this.fechaModificacion = fechaModificacion; }

    public String getUsuarioModificacion() { return usuarioModificacion; }
    public void setUsuarioModificacion(String usuarioModificacion) { this.usuarioModificacion = usuarioModificacion; }

    public String getActivo() { return activo; }
    public void setActivo(String activo) { this.activo = activo; }
}