package com.bancoldex.abogadosexternos.application.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateNotificacionParamDTO {
    
    @NotBlank(message = "El ID de campo etapa inicial es obligatorio")
    private String idCamposEtapaIni;

    @NotBlank(message = "El ID de campo etapa fin fecha es obligatorio")
    private String idCamposEtapaFinFec;

    @NotBlank(message = "El ID de campo etapa fin actividad es obligatorio")
    private String idCamposEtapaFinAct;

    @NotBlank(message = "El tipo de notificación es obligatorio")
    @Size(max = 50, message = "El tipo de notificación no puede exceder 50 caracteres")
    private String tipoNotificacion;

    private Integer diasAntes = 0;
    private Integer frecuenciaDias;
    private String mensajeTemplate;

    // Getters y Setters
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
}