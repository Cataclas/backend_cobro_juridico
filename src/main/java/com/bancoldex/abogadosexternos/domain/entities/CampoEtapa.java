package com.bancoldex.abogadosexternos.domain.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "campos_etapa")
public class CampoEtapa {

    @Id
    @Column(name = "id_campo_etapa", length = 36)
    private String idCampoEtapa;

    @Column(name = "id_campo", length = 36, nullable = false)
    private String idCampo;

    @Column(name = "id_etapas_tipo_proceso", length = 36, nullable = false)
    private String idEtapasTipoProceso;

    @Column(name = "obligatorio", columnDefinition = "CHAR(1) DEFAULT 'N'")
    private String obligatorio = "N";

    @Column(name = "orden", nullable = false)
    private Integer orden;

    @Column(name = "id_rol_responsable", length = 36, nullable = false)
    private String idRolResponsable;

    @Column(name = "tamanio_input", length = 100, nullable = false)
    private String tamanioInput;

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

    public CampoEtapa() {}

    public CampoEtapa(String idCampoEtapa, String idCampo, String idEtapasTipoProceso, Integer orden, 
                     String idRolResponsable, String tamanioInput, String usuarioCreacion) {
        this.idCampoEtapa = idCampoEtapa;
        this.idCampo = idCampo;
        this.idEtapasTipoProceso = idEtapasTipoProceso;
        this.orden = orden;
        this.idRolResponsable = idRolResponsable;
        this.tamanioInput = tamanioInput;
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
    public String getIdCampoEtapa() { return idCampoEtapa; }
    public void setIdCampoEtapa(String idCampoEtapa) { this.idCampoEtapa = idCampoEtapa; }

    public String getIdCampo() { return idCampo; }
    public void setIdCampo(String idCampo) { this.idCampo = idCampo; }

    public String getIdEtapasTipoProceso() { return idEtapasTipoProceso; }
    public void setIdEtapasTipoProceso(String idEtapasTipoProceso) { this.idEtapasTipoProceso = idEtapasTipoProceso; }

    public String getObligatorio() { return obligatorio; }
    public void setObligatorio(String obligatorio) { this.obligatorio = obligatorio; }

    public Integer getOrden() { return orden; }
    public void setOrden(Integer orden) { this.orden = orden; }

    public String getIdRolResponsable() { return idRolResponsable; }
    public void setIdRolResponsable(String idRolResponsable) { this.idRolResponsable = idRolResponsable; }

    public String getTamanioInput() { return tamanioInput; }
    public void setTamanioInput(String tamanioInput) { this.tamanioInput = tamanioInput; }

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