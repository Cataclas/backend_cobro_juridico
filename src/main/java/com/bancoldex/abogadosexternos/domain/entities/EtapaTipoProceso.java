package com.bancoldex.abogadosexternos.domain.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "etapas_tipo_proceso")
public class EtapaTipoProceso {

    @Id
    @Column(name = "id_etapas_tipo_proceso", length = 36)
    private String idEtapasTipoProceso;

    @Column(name = "id_etapa", length = 36, nullable = false)
    private String idEtapa;

    @Column(name = "id_tipo_proceso", length = 36, nullable = false)
    private String idTipoProceso;

    @Column(name = "orden", nullable = false)
    private Integer orden;

    @Column(name = "duracion_dias")
    private Integer duracionDias;



    @Column(name = "fec_creacion", nullable = false)
    private LocalDate fechaCreacion;

    @Column(name = "usuario_creacion", length = 50, nullable = false)
    private String usuarioCreacion;

    @Column(name = "fec_modificacion")
    private LocalDate fechaModificacion;

    @Column(name = "usuario_modificacion", length = 50)
    private String usuarioModificacion;

    @Column(name = "activo", columnDefinition = "CHAR(1) DEFAULT 'S'")
    private String activo = "S";

    public EtapaTipoProceso() {}

    public EtapaTipoProceso(String idEtapasTipoProceso, String idEtapa, String idTipoProceso, Integer orden, String usuarioCreacion) {
        this.idEtapasTipoProceso = idEtapasTipoProceso;
        this.idEtapa = idEtapa;
        this.idTipoProceso = idTipoProceso;
        this.orden = orden;
        this.usuarioCreacion = usuarioCreacion;
        this.fechaCreacion = LocalDate.now();
    }

    public void actualizar(String usuarioModificacion) {
        this.usuarioModificacion = usuarioModificacion;
        this.fechaModificacion = LocalDate.now();
    }

    public void inactivar(String usuarioModificacion) {
        this.activo = "N";
        actualizar(usuarioModificacion);
    }

    public boolean estaActivo() {
        return "S".equals(this.activo);
    }

    // Getters y Setters
    public String getIdEtapasTipoProceso() { return idEtapasTipoProceso; }
    public void setIdEtapasTipoProceso(String idEtapasTipoProceso) { this.idEtapasTipoProceso = idEtapasTipoProceso; }

    public String getIdEtapa() { return idEtapa; }
    public void setIdEtapa(String idEtapa) { this.idEtapa = idEtapa; }

    public String getIdTipoProceso() { return idTipoProceso; }
    public void setIdTipoProceso(String idTipoProceso) { this.idTipoProceso = idTipoProceso; }

    public Integer getOrden() { return orden; }
    public void setOrden(Integer orden) { this.orden = orden; }

    public Integer getDuracionDias() { return duracionDias; }
    public void setDuracionDias(Integer duracionDias) { this.duracionDias = duracionDias; }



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