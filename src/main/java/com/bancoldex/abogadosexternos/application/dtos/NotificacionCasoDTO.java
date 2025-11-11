package com.bancoldex.abogadosexternos.application.dtos;

import java.time.LocalDate;

public class NotificacionCasoDTO {
    private String idNotificacionCaso;
    private String idCaso;
    private LocalDate fechaEnvio;
    private String destinatario;
    private String estadoEnvio;
    private String tipoEnvio;
    private String idNotificacionParam;
    private String mensajeEnviado;
    private String errorEnvio;
    private LocalDate fechaCreacion;
    private String usuarioCreacion;
    private LocalDate fechaModificacion;
    private String usuarioModificacion;
    private String activo;

    // Getters y Setters
    public String getIdNotificacionCaso() { return idNotificacionCaso; }
    public void setIdNotificacionCaso(String idNotificacionCaso) { this.idNotificacionCaso = idNotificacionCaso; }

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