package com.bancoldex.abogadosexternos.application.dtos;

import java.time.LocalDate;

public class NotificacionParamDTO {
    private String idNotificacionParam;
    private String idCamposEtapaIni;
    private String idCamposEtapaFinFec;
    private String idCamposEtapaFinAct;
    private String tipoNotificacion;
    private Integer diasAntes;
    private Integer frecuenciaDias;
    private String mensajeTemplate;
    private LocalDate fechaCreacion;
    private String usuarioCreacion;
    private LocalDate fechaModificacion;
    private String usuarioModificacion;
    private String activo;

    // Getters y Setters
    public String getIdNotificacionParam() { return idNotificacionParam; }
    public void setIdNotificacionParam(String idNotificacionParam) { this.idNotificacionParam = idNotificacionParam; }

    public String getIdCamposEtapaIni() { return idCamposEtapaIni; }
    public void setIdCamposEtapaIni(String idCamposEtapaIni) { this.idCamposEtapaIni = idCamposEtapaIni; }

    public String getIdCamposEtapaFinFec() { return idCamposEtapaFinFec; }
    public void setIdCamposEtapaFinFec(String idCamposEtapaFinFec) { this.idCamposEtapaFinFec = idCamposEtapaFinFec; }

    public String getIdCamposEtapaFinAct() { return idCamposEtapaFinAct; }
    public void setIdCamposEtapaFinAct(String idCamposEtapaFinAct) { this.idCamposEtapaFinAct = idCamposEtapaFinAct; }

    public String getTipoNotificacion() { return tipoNotificacion; }
    public void setTipoNotificacion(String tipoNotificacion) { this.tipoNotificacion = tipoNotificacion; }

    public Integer getDiasAntes() { return diasAntes; }
    public void setDiasAntes(Integer diasAntes) { this.diasAntes = diasAntes; }

    public Integer getFrecuenciaDias() { return frecuenciaDias; }
    public void setFrecuenciaDias(Integer frecuenciaDias) { this.frecuenciaDias = frecuenciaDias; }

    public String getMensajeTemplate() { return mensajeTemplate; }
    public void setMensajeTemplate(String mensajeTemplate) { this.mensajeTemplate = mensajeTemplate; }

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