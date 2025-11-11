package com.bancoldex.abogadosexternos.application.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public class CreateNotificacionCasoDTO {
    
    @NotBlank(message = "El ID del caso es obligatorio")
    private String idCaso;

    @NotNull(message = "La fecha de envío es obligatoria")
    private LocalDate fechaEnvio;

    @NotBlank(message = "El destinatario es obligatorio")
    @Size(max = 100, message = "El destinatario no puede exceder 100 caracteres")
    private String destinatario;

    private String estadoEnvio = "PENDIENTE";

    @NotBlank(message = "El tipo de envío es obligatorio")
    @Size(max = 50, message = "El tipo de envío no puede exceder 50 caracteres")
    private String tipoEnvio;

    @NotBlank(message = "El ID del parámetro de notificación es obligatorio")
    private String idNotificacionParam;

    private String mensajeEnviado;
    private String errorEnvio;

    // Getters y Setters
    public String getIdCaso() { return idCaso; }
    public void setIdCaso(String idCaso) { this.idCaso = idCaso; }

    public LocalDate getFechaEnvio() { return fechaEnvio; }
    public void setFechaEnvio(LocalDate fechaEnvio) { this.fechaEnvio = fechaEnvio; }

    public String getDestinatario() { return destinatario; }
    public void setDestinatario(String destinatario) { this.destinatario = destinatario; }

    public String getEstadoEnvio() { return estadoEnvio; }
    public void setEstadoEnvio(String estadoEnvio) { this.estadoEnvio = estadoEnvio; }

    public String getTipoEnvio() { return tipoEnvio; }
    public void setTipoEnvio(String tipoEnvio) { this.tipoEnvio = tipoEnvio; }

    public String getIdNotificacionParam() { return idNotificacionParam; }
    public void setIdNotificacionParam(String idNotificacionParam) { this.idNotificacionParam = idNotificacionParam; }

    public String getMensajeEnviado() { return mensajeEnviado; }
    public void setMensajeEnviado(String mensajeEnviado) { this.mensajeEnviado = mensajeEnviado; }

    public String getErrorEnvio() { return errorEnvio; }
    public void setErrorEnvio(String errorEnvio) { this.errorEnvio = errorEnvio; }
}