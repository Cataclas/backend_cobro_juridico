package com.bancoldex.abogadosexternos.application.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateCasoCompletoDTO {
    
    private String idTipoProceso;
    private String grupo;
    private String jurisdiccion;
    private String idAccion;
    private String descripcionActivo;
    private String idAbogadoExterno;
    private LocalDate fechaRadicacionInterna;
    private LocalDate fechaEnvioAbogadoExterno;
    private BigDecimal valPretensiones;
    private BigDecimal valProvision;
    private BigDecimal valContingencia;
    private String castigado;
    private String calificacionRiesgo;
    private BigDecimal indice;
    private String idCiudad;
    private String observaciones;
    private LocalDate fngFecVencimiento;
    private BigDecimal fngPorcentajeGarantia;
    private String estadoInventario;
    private LocalDate fechaEstadoProceso;
    private LocalDate fechaAdmisionConcursal;
    private String entidadEncargada;
    private String numeroExpediente;
    private BigDecimal valorCertificacionCartera;
    private String juzgadoInicial;
    private String juzgadoActual;
    private String numeroProceso;
    private String estadoRama;
    private String numeroEkogui;
    private LocalDate fechaMandamientoAdmision;
    private LocalDate fechaPresentacionDemanda;
    private String abogadoInterno;
    private String borrador;
    
    private List<ContraparteDTO> contrapartes;
    private List<AvalistaDTO> avalistas;
    private List<ContratoDTO> contratos;

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ContraparteDTO {
        private String tipoIdentificacion;
        private String numIdentificacion;
        private String nombreCompleto;
        private String razonSocial;
        
        public String getTipoIdentificacion() { return tipoIdentificacion; }
        public void setTipoIdentificacion(String tipoIdentificacion) { this.tipoIdentificacion = tipoIdentificacion; }
        public String getNumIdentificacion() { return numIdentificacion; }
        public void setNumIdentificacion(String numIdentificacion) { this.numIdentificacion = numIdentificacion; }
        public String getNombreCompleto() { return nombreCompleto; }
        public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
        public String getRazonSocial() { return razonSocial; }
        public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class AvalistaDTO {
        private String tipoIdentificacion;
        private String numIdentificacion;
        private String nombreCompleto;
        
        public String getTipoIdentificacion() { return tipoIdentificacion; }
        public void setTipoIdentificacion(String tipoIdentificacion) { this.tipoIdentificacion = tipoIdentificacion; }
        public String getNumIdentificacion() { return numIdentificacion; }
        public void setNumIdentificacion(String numIdentificacion) { this.numIdentificacion = numIdentificacion; }
        public String getNombreCompleto() { return nombreCompleto; }
        public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ContratoDTO {
        private String claseContrato;
        private String numContrato;
        
        public String getClaseContrato() { return claseContrato; }
        public void setClaseContrato(String claseContrato) { this.claseContrato = claseContrato; }
        public String getNumContrato() { return numContrato; }
        public void setNumContrato(String numContrato) { this.numContrato = numContrato; }
    }

    // Getters y Setters principales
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
    public BigDecimal getValPretensiones() { return valPretensiones; }
    public void setValPretensiones(BigDecimal valPretensiones) { this.valPretensiones = valPretensiones; }
    public BigDecimal getValProvision() { return valProvision; }
    public void setValProvision(BigDecimal valProvision) { this.valProvision = valProvision; }
    public BigDecimal getValContingencia() { return valContingencia; }
    public void setValContingencia(BigDecimal valContingencia) { this.valContingencia = valContingencia; }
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
    public LocalDate getFngFecVencimiento() { return fngFecVencimiento; }
    public void setFngFecVencimiento(LocalDate fngFecVencimiento) { this.fngFecVencimiento = fngFecVencimiento; }
    public BigDecimal getFngPorcentajeGarantia() { return fngPorcentajeGarantia; }
    public void setFngPorcentajeGarantia(BigDecimal fngPorcentajeGarantia) { this.fngPorcentajeGarantia = fngPorcentajeGarantia; }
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
    public List<ContraparteDTO> getContrapartes() { return contrapartes; }
    public void setContrapartes(List<ContraparteDTO> contrapartes) { this.contrapartes = contrapartes; }
    public List<AvalistaDTO> getAvalistas() { return avalistas; }
    public void setAvalistas(List<AvalistaDTO> avalistas) { this.avalistas = avalistas; }
    public List<ContratoDTO> getContratos() { return contratos; }
    public void setContratos(List<ContratoDTO> contratos) { this.contratos = contratos; }
}