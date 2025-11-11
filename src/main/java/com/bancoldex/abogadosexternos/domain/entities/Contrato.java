package com.bancoldex.abogadosexternos.domain.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Entidad de dominio para Contrato.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Entity
@Table(name = "contratos")
public class Contrato {

    @Id
    @Column(name = "id_contrato", length = 36)
    private String idContrato;

    @Column(name = "clase_contrato", length = 50, nullable = false)
    private String claseContrato;

    @Column(name = "num_contrato", length = 50, nullable = false)
    private String numContrato;



    // Campos de auditoría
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

    // Constructores
    public Contrato() {}

    public Contrato(String idContrato, String claseContrato, String numContrato, String usuarioCreacion) {
        this.idContrato = idContrato;
        this.claseContrato = claseContrato;
        this.numContrato = numContrato;
        this.usuarioCreacion = usuarioCreacion;
        this.fechaCreacion = LocalDate.now();
    }

    // Métodos de negocio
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
    public String getIdContrato() { return idContrato; }
    public void setIdContrato(String idContrato) { this.idContrato = idContrato; }

    public String getNumContrato() { return numContrato; }
    public void setNumContrato(String numContrato) { this.numContrato = numContrato; }

    public String getClaseContrato() { return claseContrato; }
    public void setClaseContrato(String claseContrato) { this.claseContrato = claseContrato; }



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