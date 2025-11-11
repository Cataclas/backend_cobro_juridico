package com.bancoldex.abogadosexternos.domain.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "parametros")
public class Parametro {

    @Id
    @Column(name = "id_parametro", length = 36)
    private String idParametro;

    @Column(name = "categoria", length = 50, nullable = false)
    private String categoria;

    @Column(name = "nombre_parametro", length = 100, nullable = false)
    private String nombreParametro;

    @Column(name = "valor_parametro", length = 100, nullable = false)
    private String valorParametro;

    @Column(name = "descripcion", length = 500)
    private String descripcion;

    @Column(name = "modificable", columnDefinition = "CHAR(1) DEFAULT 'S'")
    private String modificable = "S";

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

    public Parametro() {}

    public Parametro(String idParametro, String categoria, String nombreParametro, String valorParametro, String usuarioCreacion) {
        this.idParametro = idParametro;
        this.categoria = categoria;
        this.nombreParametro = nombreParametro;
        this.valorParametro = valorParametro;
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

    public boolean esModificable() {
        return "S".equals(this.modificable);
    }

    // Getters y Setters
    public String getIdParametro() { return idParametro; }
    public void setIdParametro(String idParametro) { this.idParametro = idParametro; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getNombreParametro() { return nombreParametro; }
    public void setNombreParametro(String nombreParametro) { this.nombreParametro = nombreParametro; }

    public String getValorParametro() { return valorParametro; }
    public void setValorParametro(String valorParametro) { this.valorParametro = valorParametro; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getModificable() { return modificable; }
    public void setModificable(String modificable) { this.modificable = modificable; }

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