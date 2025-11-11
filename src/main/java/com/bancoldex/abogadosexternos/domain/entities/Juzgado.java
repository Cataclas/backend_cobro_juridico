package com.bancoldex.abogadosexternos.domain.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "juzgados")
public class Juzgado {

    @Id
    @Column(name = "id_juzgado")
    private String idJuzgado;

    @Column(name = "nombre_juzgado", nullable = false)
    private String nombreJuzgado;

    @Column(name = "id_ciudad", nullable = false)
    private String idCiudad;

    @Column(name = "fec_creacion", nullable = false)
    private LocalDate fechaCreacion;

    @Column(name = "usuario_creacion", nullable = false, length = 50)
    private String usuarioCreacion;

    @Column(name = "fec_modificacion")
    private LocalDate fechaModificacion;

    @Column(name = "usuario_modificacion", length = 50)
    private String usuarioModificacion;

    @Column(name = "activo", columnDefinition = "CHAR(1)")
    private String activo;

    public Juzgado() {}

    public Juzgado(String idJuzgado, String nombreJuzgado, String idCiudad, String usuarioCreacion) {
        this.idJuzgado = idJuzgado;
        this.nombreJuzgado = nombreJuzgado;
        this.idCiudad = idCiudad;
        this.usuarioCreacion = usuarioCreacion;
        this.fechaCreacion = LocalDate.now();
        this.activo = "S";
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
    public String getIdJuzgado() { return idJuzgado; }
    public void setIdJuzgado(String idJuzgado) { this.idJuzgado = idJuzgado; }

    public String getNombreJuzgado() { return nombreJuzgado; }
    public void setNombreJuzgado(String nombreJuzgado) { this.nombreJuzgado = nombreJuzgado; }

    public String getIdCiudad() { return idCiudad; }
    public void setIdCiudad(String idCiudad) { this.idCiudad = idCiudad; }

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