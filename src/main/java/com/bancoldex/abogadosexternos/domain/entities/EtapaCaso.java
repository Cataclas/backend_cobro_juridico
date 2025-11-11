package com.bancoldex.abogadosexternos.domain.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "etapas_casos")
public class EtapaCaso {

    @Id
    @Column(name = "id_etapa_caso", length = 36)
    private String idEtapaCaso;

    @Column(name = "id_etapas_tipo_proceso", length = 36, nullable = false)
    private String idEtapasTipoProceso;

    @Column(name = "id_caso", length = 36, nullable = false)
    private String idCaso;

    @Column(name = "fec_inicio")
    private LocalDate fechaInicio;

    @Column(name = "fec_fin")
    private LocalDate fechaFin;

    @Column(name = "fec_vencimiento")
    private LocalDate fechaVencimiento;

    @Column(name = "estado", length = 50)
    private String estado = "PENDIENTE";

    @Lob
    @Column(name = "observacion")
    private String observacion;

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

    public EtapaCaso() {}

    public EtapaCaso(String idEtapaCaso, String idEtapasTipoProceso, String idCaso, String usuarioCreacion) {
        this.idEtapaCaso = idEtapaCaso;
        this.idEtapasTipoProceso = idEtapasTipoProceso;
        this.idCaso = idCaso;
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
    public String getIdEtapaCaso() { return idEtapaCaso; }
    public void setIdEtapaCaso(String idEtapaCaso) { this.idEtapaCaso = idEtapaCaso; }

    public String getIdEtapasTipoProceso() { return idEtapasTipoProceso; }
    public void setIdEtapasTipoProceso(String idEtapasTipoProceso) { this.idEtapasTipoProceso = idEtapasTipoProceso; }

    public String getIdCaso() { return idCaso; }
    public void setIdCaso(String idCaso) { this.idCaso = idCaso; }

    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }

    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }

    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(LocalDate fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }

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