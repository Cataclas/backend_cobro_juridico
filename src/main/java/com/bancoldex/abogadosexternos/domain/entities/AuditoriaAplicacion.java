package com.bancoldex.abogadosexternos.domain.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "auditoria")
public class AuditoriaAplicacion {

    @Id
    @Column(name = "id_auditoria", length = 36)
    private String idAuditoria;

    @Column(name = "endpoint", length = 255, nullable = false)
    private String endpoint;

    @Column(name = "metodo_http", length = 10, nullable = false)
    private String metodoHttp;

    @Column(name = "id_usuario", length = 36, nullable = false)
    private String idUsuario;

    @Column(name = "ip_usuario", length = 45)
    private String ipUsuario;

    @Column(name = "fec_inicio", nullable = false)
    private LocalDateTime fecInicio;

    @Column(name = "tiempo_ejecucion_ms")
    private Long tiempoEjecucionMs;

    @Column(name = "estado_respuesta")
    private Integer estadoRespuesta;

    @Column(name = "exitoso", columnDefinition = "CHAR(1)")
    private String exitoso;

    @Column(name = "mensaje_error", length = 500)
    private String mensajeError;

    @Column(name = "modulo", length = 100, nullable = false)
    private String modulo;

    @Column(name = "accion", length = 100, nullable = false)
    private String accion;

    public AuditoriaAplicacion() {}

    public AuditoriaAplicacion(String endpoint, String metodoHttp, String idUsuario, String ipUsuario, String accion, String modulo) {
        this.endpoint = endpoint;
        this.metodoHttp = metodoHttp;
        this.idUsuario = idUsuario;
        this.ipUsuario = ipUsuario;
        this.accion = accion;
        this.modulo = modulo;
        this.fecInicio = LocalDateTime.now();
    }

    public void finalizar(Integer estadoRespuesta) {
        this.estadoRespuesta = estadoRespuesta;
        this.tiempoEjecucionMs = java.time.Duration.between(fecInicio, LocalDateTime.now()).toMillis();
        this.exitoso = (estadoRespuesta >= 200 && estadoRespuesta < 300) ? "S" : "N";
    }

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