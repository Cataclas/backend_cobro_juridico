package com.bancoldex.abogadosexternos.application.dtos;

import java.time.LocalDate;

public class JuzgadoDTO {
    private String idJuzgado;
    private String nombreJuzgado;
    private String idCiudad;
    private LocalDate fechaCreacion;
    private String usuarioCreacion;
    private LocalDate fechaModificacion;
    private String usuarioModificacion;
    private String activo;

    // Getters y Setters
    public String getIdJuzgado() { return idJuzgado; }
    public void setIdJuzgado(String idJuzgado) { this.idJuzgado = idJuzgado; }

    public String getNombreJuzgado() { return nombreJuzgado; }
    public void setNombreJuzgado(String nombreJuzgado) { this.nombreJuzgado = nombreJuzgado; }

    public String getIdCiudad() { return idCiudad; }
    public void setIdCiudad(String idCiudad) { this.idCiudad = idCiudad; }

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