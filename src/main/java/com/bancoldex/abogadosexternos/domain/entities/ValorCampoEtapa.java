package com.bancoldex.abogadosexternos.domain.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "valores_campos_etapa")
public class ValorCampoEtapa {

    @Id
    @Column(name = "id_valor", length = 36)
    private String idValor;

    @Column(name = "id_caso", length = 36, nullable = false)
    private String idCaso;

    @Column(name = "id_campos_etapa", length = 36, nullable = false)
    private String idCamposEtapa;

    @Column(name = "valor", length = 4000)
    private String valor;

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

    public ValorCampoEtapa() {}

    public ValorCampoEtapa(String idValor, String idCaso, String idCamposEtapa, String usuarioCreacion) {
        this.idValor = idValor;
        this.idCaso = idCaso;
        this.idCamposEtapa = idCamposEtapa;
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
    public String getIdValor() { return idValor; }
    public void setIdValor(String idValor) { this.idValor = idValor; }

    public String getIdCaso() { return idCaso; }
    public void setIdCaso(String idCaso) { this.idCaso = idCaso; }

    public String getIdCamposEtapa() { return idCamposEtapa; }
    public void setIdCamposEtapa(String idCamposEtapa) { this.idCamposEtapa = idCamposEtapa; }

    public String getValor() { return valor; }
    public void setValor(String valor) { this.valor = valor; }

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