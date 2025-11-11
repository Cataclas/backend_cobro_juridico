package com.bancoldex.abogadosexternos.application.dtos;

import java.time.LocalDate;

public class CampoDTO {
    private String idCampo;
    private String nombreCampo;
    private String tipoDato;
    private Integer longitudMaxima;
    private String valoresPermitidos;
    private LocalDate fechaCreacion;
    private String usuarioCreacion;
    private LocalDate fechaModificacion;
    private String usuarioModificacion;
    private String activo;

    // Getters y Setters
    public String getIdCampo() { return idCampo; }
    public void setIdCampo(String idCampo) { this.idCampo = idCampo; }

    public String getNombreCampo() { return nombreCampo; }
    public void setNombreCampo(String nombreCampo) { this.nombreCampo = nombreCampo; }

    public String getTipoDato() { return tipoDato; }
    public void setTipoDato(String tipoDato) { this.tipoDato = tipoDato; }

    public Integer getLongitudMaxima() { return longitudMaxima; }
    public void setLongitudMaxima(Integer longitudMaxima) { this.longitudMaxima = longitudMaxima; }

    public String getValoresPermitidos() { return valoresPermitidos; }
    public void setValoresPermitidos(String valoresPermitidos) { this.valoresPermitidos = valoresPermitidos; }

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