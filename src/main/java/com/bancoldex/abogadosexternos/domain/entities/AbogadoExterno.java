package com.bancoldex.abogadosexternos.domain.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Entidad de dominio para Abogado Externo.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Entity
@Table(name = "abogados_externos")
public class AbogadoExterno {

    @Id
    @Column(name = "id_abogado_externo", length = 36)
    private String idAbogadoExterno;

    @Column(name = "tipo_identificacion", length = 10, nullable = false)
    private String tipoIdentificacion;

    @Column(name = "num_identificacion", length = 20, nullable = false)
    private String numIdentificacion;

    @Column(name = "id_usuario", length = 36, nullable = false)
    private String idUsuario;

    @Column(name = "genero", length = 1)
    private String genero;

    @Column(name = "num_tarjeta_profesional", length = 50)
    private String numTarjetaProfesional;

    @Column(name = "id_ciudad", length = 36)
    private String idCiudad;

    @Column(name = "telefono", length = 20)
    private String telefono;

    @Column(name = "direccion", length = 255)
    private String direccion;

    @Column(name = "id_empresa_asesora", length = 36, nullable = false)
    private String idEmpresaAsesora;

    // Campos de auditoría
    @Column(name = "fec_creacion", nullable = false)
    private LocalDate fecCreacion;

    @Column(name = "usuario_creacion", length = 50, nullable = false)
    private String usuarioCreacion;

    @Column(name = "fec_modificacion")
    private LocalDate fecModificacion;

    @Column(name = "usuario_modificacion", length = 50)
    private String usuarioModificacion;

    @Column(name = "activo", columnDefinition = "CHAR(1)")
    private String activo = "S";

    // Constructores
    public AbogadoExterno() {}

    public AbogadoExterno(String idAbogadoExterno, String tipoIdentificacion, String numIdentificacion,
                         String idUsuario, String idEmpresaAsesora, String usuarioCreacion) {
        this.idAbogadoExterno = idAbogadoExterno;
        this.tipoIdentificacion = tipoIdentificacion;
        this.numIdentificacion = numIdentificacion;
        this.idUsuario = idUsuario;
        this.idEmpresaAsesora = idEmpresaAsesora;
        this.usuarioCreacion = usuarioCreacion;
        this.fecCreacion = LocalDate.now();
        this.activo = "S";
    }

    public void marcarComoModificado(String usuario) {
        this.fecModificacion = LocalDate.now();
        this.usuarioModificacion = usuario;
    }

    public void desactivar(String usuario) {
        this.activo = "N";
        marcarComoModificado(usuario);
    }

    // Getters y Setters
    public String getIdAbogadoExterno() { return idAbogadoExterno; }
    public void setIdAbogadoExterno(String idAbogadoExterno) { this.idAbogadoExterno = idAbogadoExterno; }

    public String getTipoIdentificacion() { return tipoIdentificacion; }
    public void setTipoIdentificacion(String tipoIdentificacion) { this.tipoIdentificacion = tipoIdentificacion; }

    public String getNumIdentificacion() { return numIdentificacion; }
    public void setNumIdentificacion(String numIdentificacion) { this.numIdentificacion = numIdentificacion; }

    public String getIdUsuario() { return idUsuario; }
    public void setIdUsuario(String idUsuario) { this.idUsuario = idUsuario; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public String getNumTarjetaProfesional() { return numTarjetaProfesional; }
    public void setNumTarjetaProfesional(String numTarjetaProfesional) { this.numTarjetaProfesional = numTarjetaProfesional; }

    public String getIdCiudad() { return idCiudad; }
    public void setIdCiudad(String idCiudad) { this.idCiudad = idCiudad; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getIdEmpresaAsesora() { return idEmpresaAsesora; }
    public void setIdEmpresaAsesora(String idEmpresaAsesora) { this.idEmpresaAsesora = idEmpresaAsesora; }

    public LocalDate getFecCreacion() { return fecCreacion; }
    public void setFecCreacion(LocalDate fecCreacion) { this.fecCreacion = fecCreacion; }

    public String getUsuarioCreacion() { return usuarioCreacion; }
    public void setUsuarioCreacion(String usuarioCreacion) { this.usuarioCreacion = usuarioCreacion; }

    public LocalDate getFecModificacion() { return fecModificacion; }
    public void setFecModificacion(LocalDate fecModificacion) { this.fecModificacion = fecModificacion; }

    public String getUsuarioModificacion() { return usuarioModificacion; }
    public void setUsuarioModificacion(String usuarioModificacion) { this.usuarioModificacion = usuarioModificacion; }

    public String getActivo() { return activo; }
    public void setActivo(String activo) { this.activo = activo; }
}