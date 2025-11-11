package com.bancoldex.abogadosexternos.domain.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "tipos_proceso")
public class TipoProceso {

    @Id
    @Column(name = "id_tipo_proceso", length = 36)
    private String idTipoProceso;

    @Column(name = "nombre_tipo_proceso", length = 100, nullable = false)
    private String nombreTipoProceso;

    @Column(name = "descripcion", length = 500)
    private String descripcion;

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

    public TipoProceso() {}

    public TipoProceso(String idTipoProceso, String nombreTipoProceso, String usuarioCreacion) {
        this.idTipoProceso = idTipoProceso;
        this.nombreTipoProceso = nombreTipoProceso;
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
    public String getIdTipoProceso() { return idTipoProceso; }
    public void setIdTipoProceso(String idTipoProceso) { this.idTipoProceso = idTipoProceso; }

    public String getNombreTipoProceso() { return nombreTipoProceso; }
    public void setNombreTipoProceso(String nombreTipoProceso) { this.nombreTipoProceso = nombreTipoProceso; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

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