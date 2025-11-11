package com.bancoldex.abogadosexternos.domain.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entidad de dominio para la relación Contrato-Caso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Entity
@Table(name = "contratos_caso")
public class ContratoCaso {

    @Id
    @Column(name = "id_contrato_caso", length = 36)
    private String idContratoCaso;

    @Column(name = "id_contrato", length = 36, nullable = false)
    private String idContrato;

    @Column(name = "id_caso", length = 36, nullable = false)
    private String idCaso;

    @Column(name = "fec_creacion", nullable = false)
    private LocalDateTime fecCreacion;

    @Column(name = "usuario_creacion", length = 50, nullable = false)
    private String usuarioCreacion;

    @Column(name = "fec_modificacion")
    private LocalDateTime fecModificacion;

    @Column(name = "usuario_modificacion", length = 50)
    private String usuarioModificacion;

    @Column(name = "activo", columnDefinition = "CHAR(1)")
    private String activo = "S";

    // Constructores
    public ContratoCaso() {}

    public ContratoCaso(String idContratoCaso, String idContrato, String idCaso, String usuarioCreacion) {
        this.idContratoCaso = idContratoCaso;
        this.idContrato = idContrato;
        this.idCaso = idCaso;
        this.usuarioCreacion = usuarioCreacion;
        this.fecCreacion = LocalDateTime.now();
        this.activo = "S";
    }

    // Getters y Setters
    public String getIdContratoCaso() { return idContratoCaso; }
    public void setIdContratoCaso(String idContratoCaso) { this.idContratoCaso = idContratoCaso; }

    public String getIdContrato() { return idContrato; }
    public void setIdContrato(String idContrato) { this.idContrato = idContrato; }

    public String getIdCaso() { return idCaso; }
    public void setIdCaso(String idCaso) { this.idCaso = idCaso; }

    public LocalDateTime getFecCreacion() { return fecCreacion; }
    public void setFecCreacion(LocalDateTime fecCreacion) { this.fecCreacion = fecCreacion; }

    public String getUsuarioCreacion() { return usuarioCreacion; }
    public void setUsuarioCreacion(String usuarioCreacion) { this.usuarioCreacion = usuarioCreacion; }

    public LocalDateTime getFecModificacion() { return fecModificacion; }
    public void setFecModificacion(LocalDateTime fecModificacion) { this.fecModificacion = fecModificacion; }

    public String getUsuarioModificacion() { return usuarioModificacion; }
    public void setUsuarioModificacion(String usuarioModificacion) { this.usuarioModificacion = usuarioModificacion; }

    public String getActivo() { return activo; }
    public void setActivo(String activo) { this.activo = activo; }

    public void marcarComoModificado(String usuario) {
        this.fecModificacion = LocalDateTime.now();
        this.usuarioModificacion = usuario;
    }

    public void desactivar(String usuario) {
        this.activo = "N";
        marcarComoModificado(usuario);
    }
}