package com.bancoldex.abogadosexternos.domain.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidad de dominio para la relación Avalista-Caso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Entity
@Table(name = "avalistas_caso")
public class AvalistaCaso {

    @Id
    @Column(name = "id_avalistas_caso", length = 36)
    private String idAvalistasCaso;

    @Column(name = "id_avalista", length = 36, nullable = false)
    private String idAvalista;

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
    public AvalistaCaso() {}

    public AvalistaCaso(String idAvalistasCaso, String idAvalista, String idCaso, String usuarioCreacion) {
        this.idAvalistasCaso = idAvalistasCaso;
        this.idAvalista = idAvalista;
        this.idCaso = idCaso;
        this.usuarioCreacion = usuarioCreacion;
        this.fecCreacion = LocalDateTime.now();
        this.activo = "S";
    }

    // Getters y Setters
    public String getIdAvalistasCaso() { return idAvalistasCaso; }
    public void setIdAvalistasCaso(String idAvalistasCaso) { this.idAvalistasCaso = idAvalistasCaso; }

    public String getIdAvalista() { return idAvalista; }
    public void setIdAvalista(String idAvalista) { this.idAvalista = idAvalista; }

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