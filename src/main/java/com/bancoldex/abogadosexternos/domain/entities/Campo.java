package com.bancoldex.abogadosexternos.domain.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "campos")
public class Campo {

    @Id
    @Column(name = "id_campo", length = 36)
    private String idCampo;

    @Column(name = "nombre_campo", length = 100, nullable = false)
    private String nombreCampo;

    @Column(name = "tipo_dato", length = 50, nullable = false)
    private String tipoDato;

    @Column(name = "longitud_maxima")
    private Integer longitudMaxima;

    @Column(name = "campo_json", length = 100)
    private String campoJson;

    @Lob
    @Column(name = "valores_permitidos")
    private String valoresPermitidos;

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

    public Campo() {}

    public Campo(String idCampo, String nombreCampo, String tipoDato, String usuarioCreacion) {
        this.idCampo = idCampo;
        this.nombreCampo = nombreCampo;
        this.tipoDato = tipoDato;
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
    public String getIdCampo() { return idCampo; }
    public void setIdCampo(String idCampo) { this.idCampo = idCampo; }

    public String getNombreCampo() { return nombreCampo; }
    public void setNombreCampo(String nombreCampo) { this.nombreCampo = nombreCampo; }

    public String getTipoDato() { return tipoDato; }
    public void setTipoDato(String tipoDato) { this.tipoDato = tipoDato; }

    public Integer getLongitudMaxima() { return longitudMaxima; }
    public void setLongitudMaxima(Integer longitudMaxima) { this.longitudMaxima = longitudMaxima; }

    public String getValoresPermitidos() { return valoresPermitidos; }
    public void setValoresPermitidos(String valoresPermitidos) { this.valoresPermitidos = valoresPermitidos; }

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

    public String getCampoJson() { return campoJson; }
    public void setCampoJson(String campoJson) { this.campoJson = campoJson; }
}