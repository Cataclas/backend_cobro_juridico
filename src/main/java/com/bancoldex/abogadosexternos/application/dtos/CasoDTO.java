package com.bancoldex.abogadosexternos.application.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO para Caso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Schema(description = "DTO de caso legal")
public class CasoDTO {

    @Schema(description = "ID único del caso", example = "550e8400-e29b-41d4-a716-446655440000")
    private String idCaso;

    @Schema(description = "Número consecutivo del caso", example = "12345")
    private Long numCaso;

    @NotBlank(message = "El tipo de proceso es obligatorio")
    @Size(max = 36, message = "El tipo de proceso no puede exceder 36 caracteres")
    private String idTipoProceso;

    @Size(max = 100, message = "El grupo no puede exceder 100 caracteres")
    private String grupo;

    @Size(max = 100, message = "La jurisdicción no puede exceder 100 caracteres")
    private String jurisdiccion;

    @NotBlank(message = "La acción es obligatoria")
    @Size(max = 36, message = "La acción no puede exceder 36 caracteres")
    private String idAccion;

    @Size(max = 1000, message = "La descripción del activo no puede exceder 1000 caracteres")
    private String descripcionActivo;

    @Size(max = 36, message = "El abogado externo no puede exceder 36 caracteres")
    private String idAbogadoExterno;

    private LocalDate fechaRadicacionInterna;
    private LocalDate fechaEnvioAbogadoExterno;



    private BigDecimal valorPretensiones;
    private BigDecimal valorProvision;
    private BigDecimal valorContingencia;

    @Pattern(regexp = "^[SN]$", message = "Castigado debe ser 'S' o 'N' (mayúsculas)")
    private String castigado;

    @Size(max = 50, message = "La calificación de riesgo no puede exceder 50 caracteres")
    private String calificacionRiesgo;

    private BigDecimal indice;

    @Size(max = 36, message = "La ciudad no puede exceder 36 caracteres")
    private String idCiudad;

    private String observaciones;

    @Size(max = 100, message = "El estado de inventario no puede exceder 100 caracteres")
    private String estadoInventario;

    private LocalDate fechaEstadoProceso;
    private LocalDate fechaAdmisionConcursal;

    @Size(max = 200, message = "La entidad encargada no puede exceder 200 caracteres")
    private String entidadEncargada;

    @Size(max = 100, message = "El número de expediente no puede exceder 100 caracteres")
    private String numeroExpediente;

    private BigDecimal valorCertificacionCartera;

    @Size(max = 200, message = "El juzgado inicial no puede exceder 200 caracteres")
    private String juzgadoInicial;

    @Size(max = 200, message = "El juzgado actual no puede exceder 200 caracteres")
    private String juzgadoActual;

    @Size(max = 100, message = "El número de proceso no puede exceder 100 caracteres")
    private String numeroProceso;

    @Size(max = 100, message = "El estado rama no puede exceder 100 caracteres")
    private String estadoRama;

    @Size(max = 100, message = "El número EKOGUI no puede exceder 100 caracteres")
    private String numeroEkogui;

    private LocalDate fechaMandamientoAdmision;

    private LocalDate fechaPresentacionDemanda;

    @Size(max = 100, message = "El abogado interno no puede exceder 100 caracteres")
    private String abogadoInterno;

    @Schema(description = "Indica si el caso es un borrador", example = "S", allowableValues = {"S", "N"})
    @Pattern(regexp = "^[SN]$", message = "Borrador debe ser 'S' o 'N' (mayúsculas)")
    private String borrador;

    // Constructores
    public CasoDTO() {}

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