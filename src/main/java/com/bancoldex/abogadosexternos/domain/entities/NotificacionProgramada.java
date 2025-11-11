package com.bancoldex.abogadosexternos.domain.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notificaciones_programadas")
public class NotificacionProgramada {

    @Id
    @Column(name = "id_notificacion", length = 36)
    private String idNotificacion;

    @Column(name = "id_etapa_caso", length = 36, nullable = false)
    private String idEtapaCaso;

    @Column(name = "id_notificacion_param", length = 36, nullable = false)
    private String idNotificacionParam;

    @Column(name = "fecha_programada", nullable = false)
    private LocalDateTime fechaProgramada;

    @Column(name = "enviado", columnDefinition = "CHAR(1) DEFAULT 'N'")
    private String enviado = "N";

    @Column(name = "fecha_envio")
    private LocalDateTime fechaEnvio;

    @Column(name = "intentos")
    private Integer intentos = 0;

    @Column(name = "fec_creacion", nullable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "usuario_creacion", length = 50, nullable = false)
    private String usuarioCreacion;

    @Column(name = "activo", columnDefinition = "CHAR(1) DEFAULT 'S'")
    private String activo = "S";

    public NotificacionProgramada() {}

    public NotificacionProgramada(String idNotificacion, String idEtapaCaso, String idNotificacionParam, 
                                LocalDateTime fechaProgramada, String usuarioCreacion) {
        this.idNotificacion = idNotificacion;
        this.idEtapaCaso = idEtapaCaso;
        this.idNotificacionParam = idNotificacionParam;
        this.fechaProgramada = fechaProgramada;
        this.usuarioCreacion = usuarioCreacion;
        this.fechaCreacion = LocalDateTime.now();
    }

    public void marcarComoEnviado() {
        this.enviado = "S";
        this.fechaEnvio = LocalDateTime.now();
    }

    public void incrementarIntentos() {
        this.intentos++;
    }

    public boolean fueEnviado() {
        return "S".equals(this.enviado);
    }

    public boolean estaActivo() {
        return "S".equals(this.activo);
    }

    // Getters y Setters
    public String getIdNotificacion() { return idNotificacion; }
    public void setIdNotificacion(String idNotificacion) { this.idNotificacion = idNotificacion; }

    public String getIdEtapaCaso() { return idEtapaCaso; }
    public void setIdEtapaCaso(String idEtapaCaso) { this.idEtapaCaso = idEtapaCaso; }

    public String getIdNotificacionParam() { return idNotificacionParam; }
    public void setIdNotificacionParam(String idNotificacionParam) { this.idNotificacionParam = idNotificacionParam; }

    public LocalDateTime getFechaProgramada() { return fechaProgramada; }
    public void setFechaProgramada(LocalDateTime fechaProgramada) { this.fechaProgramada = fechaProgramada; }

    public String getEnviado() { return enviado; }
    public void setEnviado(String enviado) { this.enviado = enviado; }

    public LocalDateTime getFechaEnvio() { return fechaEnvio; }
    public void setFechaEnvio(LocalDateTime fechaEnvio) { this.fechaEnvio = fechaEnvio; }

    public Integer getIntentos() { return intentos; }
    public void setIntentos(Integer intentos) { this.intentos = intentos; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public String getUsuarioCreacion() { return usuarioCreacion; }
    public void setUsuarioCreacion(String usuarioCreacion) { this.usuarioCreacion = usuarioCreacion; }

    public String getActivo() { return activo; }
    public void setActivo(String activo) { this.activo = activo; }
}