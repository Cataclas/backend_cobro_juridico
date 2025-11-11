package com.bancoldex.abogadosexternos.application.dtos;

import java.time.LocalDate;

public class ValorCampoEtapaDTO {
    private String idValor;
    private String idCaso;
    private String idCamposEtapa;
    private String valor;
    private LocalDate fechaCreacion;
    private String usuarioCreacion;
    private LocalDate fechaModificacion;
    private String usuarioModificacion;
    private String activo;

    // Getters y Setters
    public String getIdValor() { return idValor; }
    public void setIdValor(String idValor) { this.idValor = idValor; }

    public String getIdCaso() { return idCaso; }
    public void setIdCaso(String idCaso) { this.idCaso = idCaso; }

    public String getIdCamposEtapa() { return idCamposEtapa; }
    public void setIdCamposEtapa(String idCamposEtapa) { this.idCamposEtapa = idCamposEtapa; }

    public String getValor() { return valor; }
    public void setValor(String valor) { this.valor = valor; }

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