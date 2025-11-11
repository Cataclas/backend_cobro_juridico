package com.bancoldex.abogadosexternos.application.dtos;

import java.time.LocalDate;

public class CampoEtapaDTO {
    private String idCampoEtapa;
    private String idCampo;
    private String idEtapasTipoProceso;
    private String obligatorio;
    private Integer orden;
    private String idRolResponsable;
    private String tamanioInput;
    private LocalDate fechaCreacion;
    private String usuarioCreacion;
    private LocalDate fechaModificacion;
    private String usuarioModificacion;
    private String activo;

    // Getters y Setters
    public String getIdCampoEtapa() { return idCampoEtapa; }
    public void setIdCampoEtapa(String idCampoEtapa) { this.idCampoEtapa = idCampoEtapa; }

    public String getIdCampo() { return idCampo; }
    public void setIdCampo(String idCampo) { this.idCampo = idCampo; }

    public String getIdEtapasTipoProceso() { return idEtapasTipoProceso; }
    public void setIdEtapasTipoProceso(String idEtapasTipoProceso) { this.idEtapasTipoProceso = idEtapasTipoProceso; }

    public String getObligatorio() { return obligatorio; }
    public void setObligatorio(String obligatorio) { this.obligatorio = obligatorio; }

    public Integer getOrden() { return orden; }
    public void setOrden(Integer orden) { this.orden = orden; }

    public String getIdRolResponsable() { return idRolResponsable; }
    public void setIdRolResponsable(String idRolResponsable) { this.idRolResponsable = idRolResponsable; }

    public String getTamanioInput() { return tamanioInput; }
    public void setTamanioInput(String tamanioInput) { this.tamanioInput = tamanioInput; }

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