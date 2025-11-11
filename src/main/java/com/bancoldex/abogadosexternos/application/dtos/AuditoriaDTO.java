package com.bancoldex.abogadosexternos.application.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;

public class AuditoriaDTO {
    private String idAuditoria;
    private String endpoint;
    private String metodoHttp;
    private String idUsuario;
    private String ipUsuario;
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    private LocalDateTime fecInicio;
    private Long tiempoEjecucionMs;
    private Integer estadoRespuesta;
    private String exitoso;
    private String mensajeError;
    private String modulo;
    private String accion;

    // Getters y Setters
    public String getIdAuditoria() { return idAuditoria; }
    public void setIdAuditoria(String idAuditoria) { this.idAuditoria = idAuditoria; }

    public String getEndpoint() { return endpoint; }
    public void setEndpoint(String endpoint) { this.endpoint = endpoint; }

    public String getMetodoHttp() { return metodoHttp; }
    public void setMetodoHttp(String metodoHttp) { this.metodoHttp = metodoHttp; }

    public String getIdUsuario() { return idUsuario; }
    public void setIdUsuario(String idUsuario) { this.idUsuario = idUsuario; }

    public String getIpUsuario() { return ipUsuario; }
    public void setIpUsuario(String ipUsuario) { this.ipUsuario = ipUsuario; }

    public LocalDateTime getFecInicio() { return fecInicio; }
    public void setFecInicio(LocalDateTime fecInicio) { this.fecInicio = fecInicio; }

    public Long getTiempoEjecucionMs() { return tiempoEjecucionMs; }
    public void setTiempoEjecucionMs(Long tiempoEjecucionMs) { this.tiempoEjecucionMs = tiempoEjecucionMs; }

    public Integer getEstadoRespuesta() { return estadoRespuesta; }
    public void setEstadoRespuesta(Integer estadoRespuesta) { this.estadoRespuesta = estadoRespuesta; }

    public String getExitoso() { return exitoso; }
    public void setExitoso(String exitoso) { this.exitoso = exitoso; }

    public String getMensajeError() { return mensajeError; }
    public void setMensajeError(String mensajeError) { this.mensajeError = mensajeError; }

    public String getModulo() { return modulo; }
    public void setModulo(String modulo) { this.modulo = modulo; }

    public String getAccion() { return accion; }
    public void setAccion(String accion) { this.accion = accion; }
}