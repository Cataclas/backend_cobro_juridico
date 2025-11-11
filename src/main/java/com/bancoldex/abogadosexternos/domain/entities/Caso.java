package com.bancoldex.abogadosexternos.domain.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entidad de dominio para Caso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Entity
@Table(name = "casos")
public class Caso {

    @Id
    @Column(name = "id_caso", length = 36)
    private String idCaso;

    @Column(name = "num_caso", unique = true)
    private Long numCaso;

    @Column(name = "id_tipo_proceso", length = 36, nullable = false)
    private String idTipoProceso;

    @Column(name = "grupo", length = 100)
    private String grupo;

    @Column(name = "jurisdiccion", length = 100)
    private String jurisdiccion;

    @Column(name = "id_accion", length = 36, nullable = false)
    private String idAccion;

    @Column(name = "descripcion_activo", length = 1000)
    private String descripcionActivo;

    @Column(name = "id_abogado_externo", length = 36)
    private String idAbogadoExterno;

    @Column(name = "fec_radicacion_interna")
    private LocalDate fechaRadicacionInterna;

    @Column(name = "fec_envio_abogado_externo")
    private LocalDate fechaEnvioAbogadoExterno;



    @Column(name = "val_pretensiones", precision = 18, scale = 2)
    private BigDecimal valorPretensiones;

    @Column(name = "val_provision", precision = 18, scale = 2)
    private BigDecimal valorProvision;

    @Column(name = "val_contingencia", precision = 18, scale = 2)
    private BigDecimal valorContingencia;

    @Column(name = "castigado", columnDefinition = "CHAR(1) DEFAULT 'N'")
    private String castigado = "N";

    @Column(name = "calificacion_riesgo", length = 50)
    private String calificacionRiesgo;

    @Column(name = "indice", precision = 5, scale = 2)
    private BigDecimal indice;

    @Column(name = "id_ciudad", length = 36)
    private String idCiudad;

    @Column(name = "observaciones", length = 2000)
    private String observaciones;

    @Column(name = "estado_inventario", length = 100)
    private String estadoInventario;

    @Column(name = "fec_estado_proceso")
    private LocalDate fechaEstadoProceso;

    @Column(name = "fec_admision_concursal")
    private LocalDate fechaAdmisionConcursal;

    @Column(name = "entidad_encargada", length = 200)
    private String entidadEncargada;

    @Column(name = "num_expediente", length = 100)
    private String numeroExpediente;

    @Column(name = "val_certificacion_cartera", precision = 18, scale = 2)
    private BigDecimal valorCertificacionCartera;

    @Column(name = "juzgado_inicial", length = 200)
    private String juzgadoInicial;

    @Column(name = "juzgado_actual", length = 200)
    private String juzgadoActual;

    @Column(name = "num_proceso", length = 100)
    private String numeroProceso;

    @Column(name = "estado_rama", length = 100)
    private String estadoRama;

    @Column(name = "num_ekogui", length = 100)
    private String numeroEkogui;

    @Column(name = "fec_mandamiento_admision")
    private LocalDate fechaMandamientoAdmision;

    @Column(name = "fec_presentacion_demanda")
    private LocalDate fechaPresentacionDemanda;

    @Column(name = "abogado_interno", length = 100)
    private String abogadoInterno;

    @Column(name = "borrador", columnDefinition = "CHAR(1) DEFAULT 'S'")
    private String borrador = "S";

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
    public Caso() {}

    public Caso(String idCaso, String idTipoProceso, String idAccion, String usuarioCreacion) {
        this.idCaso = idCaso;
        this.idTipoProceso = idTipoProceso;
        this.idAccion = idAccion;
        this.usuarioCreacion = usuarioCreacion;
        this.fechaCreacion = LocalDate.now();
        this.activo = "S";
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
    public String getIdCaso() { return idCaso; }
    public void setIdCaso(String idCaso) { this.idCaso = idCaso; }

    public Long getNumCaso() { return numCaso; }
    public void setNumCaso(Long numCaso) { this.numCaso = numCaso; }

    public String getIdTipoProceso() { return idTipoProceso; }
    public void setIdTipoProceso(String idTipoProceso) { this.idTipoProceso = idTipoProceso; }

    public String getGrupo() { return grupo; }
    public void setGrupo(String grupo) { this.grupo = grupo; }

    public String getJurisdiccion() { return jurisdiccion; }
    public void setJurisdiccion(String jurisdiccion) { this.jurisdiccion = jurisdiccion; }

    public String getIdAccion() { return idAccion; }
    public void setIdAccion(String idAccion) { this.idAccion = idAccion; }

    public String getDescripcionActivo() { return descripcionActivo; }
    public void setDescripcionActivo(String descripcionActivo) { this.descripcionActivo = descripcionActivo; }

    public String getIdAbogadoExterno() { return idAbogadoExterno; }
    public void setIdAbogadoExterno(String idAbogadoExterno) { this.idAbogadoExterno = idAbogadoExterno; }

    public LocalDate getFechaRadicacionInterna() { return fechaRadicacionInterna; }
    public void setFechaRadicacionInterna(LocalDate fechaRadicacionInterna) { this.fechaRadicacionInterna = fechaRadicacionInterna; }

    public LocalDate getFechaEnvioAbogadoExterno() { return fechaEnvioAbogadoExterno; }
    public void setFechaEnvioAbogadoExterno(LocalDate fechaEnvioAbogadoExterno) { this.fechaEnvioAbogadoExterno = fechaEnvioAbogadoExterno; }



    public BigDecimal getValorPretensiones() { return valorPretensiones; }
    public void setValorPretensiones(BigDecimal valorPretensiones) { this.valorPretensiones = valorPretensiones; }

    public BigDecimal getValorProvision() { return valorProvision; }
    public void setValorProvision(BigDecimal valorProvision) { this.valorProvision = valorProvision; }

    public BigDecimal getValorContingencia() { return valorContingencia; }
    public void setValorContingencia(BigDecimal valorContingencia) { this.valorContingencia = valorContingencia; }

    public String getCastigado() { return castigado; }
    public void setCastigado(String castigado) { this.castigado = castigado; }

    public String getCalificacionRiesgo() { return calificacionRiesgo; }
    public void setCalificacionRiesgo(String calificacionRiesgo) { this.calificacionRiesgo = calificacionRiesgo; }

    public BigDecimal getIndice() { return indice; }
    public void setIndice(BigDecimal indice) { this.indice = indice; }

    public String getIdCiudad() { return idCiudad; }
    public void setIdCiudad(String idCiudad) { this.idCiudad = idCiudad; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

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

    public String getEstadoInventario() { return estadoInventario; }
    public void setEstadoInventario(String estadoInventario) { this.estadoInventario = estadoInventario; }

    public LocalDate getFechaEstadoProceso() { return fechaEstadoProceso; }
    public void setFechaEstadoProceso(LocalDate fechaEstadoProceso) { this.fechaEstadoProceso = fechaEstadoProceso; }

    public LocalDate getFechaAdmisionConcursal() { return fechaAdmisionConcursal; }
    public void setFechaAdmisionConcursal(LocalDate fechaAdmisionConcursal) { this.fechaAdmisionConcursal = fechaAdmisionConcursal; }

    public String getEntidadEncargada() { return entidadEncargada; }
    public void setEntidadEncargada(String entidadEncargada) { this.entidadEncargada = entidadEncargada; }

    public String getNumeroExpediente() { return numeroExpediente; }
    public void setNumeroExpediente(String numeroExpediente) { this.numeroExpediente = numeroExpediente; }

    public BigDecimal getValorCertificacionCartera() { return valorCertificacionCartera; }
    public void setValorCertificacionCartera(BigDecimal valorCertificacionCartera) { this.valorCertificacionCartera = valorCertificacionCartera; }

    public String getJuzgadoInicial() { return juzgadoInicial; }
    public void setJuzgadoInicial(String juzgadoInicial) { this.juzgadoInicial = juzgadoInicial; }

    public String getJuzgadoActual() { return juzgadoActual; }
    public void setJuzgadoActual(String juzgadoActual) { this.juzgadoActual = juzgadoActual; }

    public String getNumeroProceso() { return numeroProceso; }
    public void setNumeroProceso(String numeroProceso) { this.numeroProceso = numeroProceso; }

    public String getEstadoRama() { return estadoRama; }
    public void setEstadoRama(String estadoRama) { this.estadoRama = estadoRama; }

    public String getNumeroEkogui() { return numeroEkogui; }
    public void setNumeroEkogui(String numeroEkogui) { this.numeroEkogui = numeroEkogui; }

    public LocalDate getFechaMandamientoAdmision() { return fechaMandamientoAdmision; }
    public void setFechaMandamientoAdmision(LocalDate fechaMandamientoAdmision) { this.fechaMandamientoAdmision = fechaMandamientoAdmision; }

    public LocalDate getFechaPresentacionDemanda() { return fechaPresentacionDemanda; }
    public void setFechaPresentacionDemanda(LocalDate fechaPresentacionDemanda) { this.fechaPresentacionDemanda = fechaPresentacionDemanda; }

    public String getAbogadoInterno() { return abogadoInterno; }
    public void setAbogadoInterno(String abogadoInterno) { this.abogadoInterno = abogadoInterno; }

    public String getBorrador() { return borrador; }
    public void setBorrador(String borrador) { this.borrador = borrador; }
}