package com.bancoldex.abogadosexternos.application.dtos;

import java.time.LocalDate;
import java.util.Map;

public class ExportCasoDTO {
    private String numCaso;
    private String tipoProceso;
    private String grupo;
    private String jurisdiccion;
    private String accion;
    private String contraparte1;
    private String contraparte2;
    private String avalista1;
    private String avalista2;
    private String contratos1;
    private String contratos2;
    private String descripcionActivo;
    private String abogadoExterno;
    private String abogadoExternoIdentificacion;
    private String abogadoExternoGenero;
    private String abogadoExternoCiudad;
    private String abogadoExternoTelefono;
    private String abogadoExternoDireccion;
    private String abogadoExternoEmail;
    private LocalDate fecRadicacionInterna;
    private LocalDate fecEnvioAbogadoExterno;
    private Double valPretensiones;
    private Double valProvision;
    private Double valContingencia;
    private String castigado;
    private String calificacionRiesgo;
    private Double indice;
    private String ciudad;
    private String observaciones;
    private String estadoInventario;
    private LocalDate fecEstadoProceso;
    private LocalDate fecAdmisionConcursal;
    private String entidadEncargada;
    private String numExpediente;
    private Double valCertificacionCartera;
    private String juzgadoInicial;
    private String juzgadoActual;
    private String numProceso;
    private String estadoRama;
    private String numEkogui;
    private LocalDate fecMandamientoAdmision;
    private LocalDate fecPresentacionDemanda;
    private String abogadoInterno;
    private Map<String, Object> camposDinamicos;

    // Getters and Setters
    public String getNumCaso() { return numCaso; }
    public void setNumCaso(String numCaso) { this.numCaso = numCaso; }
    public String getTipoProceso() { return tipoProceso; }
    public void setTipoProceso(String tipoProceso) { this.tipoProceso = tipoProceso; }
    public String getGrupo() { return grupo; }
    public void setGrupo(String grupo) { this.grupo = grupo; }
    public String getJurisdiccion() { return jurisdiccion; }
    public void setJurisdiccion(String jurisdiccion) { this.jurisdiccion = jurisdiccion; }
    public String getAccion() { return accion; }
    public void setAccion(String accion) { this.accion = accion; }
    public String getContraparte1() { return contraparte1; }
    public void setContraparte1(String contraparte1) { this.contraparte1 = contraparte1; }
    public String getContraparte2() { return contraparte2; }
    public void setContraparte2(String contraparte2) { this.contraparte2 = contraparte2; }
    public String getAvalista1() { return avalista1; }
    public void setAvalista1(String avalista1) { this.avalista1 = avalista1; }
    public String getAvalista2() { return avalista2; }
    public void setAvalista2(String avalista2) { this.avalista2 = avalista2; }
    public String getContratos1() { return contratos1; }
    public void setContratos1(String contratos1) { this.contratos1 = contratos1; }
    public String getContratos2() { return contratos2; }
    public void setContratos2(String contratos2) { this.contratos2 = contratos2; }
    public String getDescripcionActivo() { return descripcionActivo; }
    public void setDescripcionActivo(String descripcionActivo) { this.descripcionActivo = descripcionActivo; }
    public String getAbogadoExterno() { return abogadoExterno; }
    public void setAbogadoExterno(String abogadoExterno) { this.abogadoExterno = abogadoExterno; }
    public String getAbogadoExternoIdentificacion() { return abogadoExternoIdentificacion; }
    public void setAbogadoExternoIdentificacion(String abogadoExternoIdentificacion) { this.abogadoExternoIdentificacion = abogadoExternoIdentificacion; }
    public String getAbogadoExternoGenero() { return abogadoExternoGenero; }
    public void setAbogadoExternoGenero(String abogadoExternoGenero) { this.abogadoExternoGenero = abogadoExternoGenero; }
    public String getAbogadoExternoCiudad() { return abogadoExternoCiudad; }
    public void setAbogadoExternoCiudad(String abogadoExternoCiudad) { this.abogadoExternoCiudad = abogadoExternoCiudad; }
    public String getAbogadoExternoTelefono() { return abogadoExternoTelefono; }
    public void setAbogadoExternoTelefono(String abogadoExternoTelefono) { this.abogadoExternoTelefono = abogadoExternoTelefono; }
    public String getAbogadoExternoDireccion() { return abogadoExternoDireccion; }
    public void setAbogadoExternoDireccion(String abogadoExternoDireccion) { this.abogadoExternoDireccion = abogadoExternoDireccion; }
    public String getAbogadoExternoEmail() { return abogadoExternoEmail; }
    public void setAbogadoExternoEmail(String abogadoExternoEmail) { this.abogadoExternoEmail = abogadoExternoEmail; }
    public LocalDate getFecRadicacionInterna() { return fecRadicacionInterna; }
    public void setFecRadicacionInterna(LocalDate fecRadicacionInterna) { this.fecRadicacionInterna = fecRadicacionInterna; }
    public LocalDate getFecEnvioAbogadoExterno() { return fecEnvioAbogadoExterno; }
    public void setFecEnvioAbogadoExterno(LocalDate fecEnvioAbogadoExterno) { this.fecEnvioAbogadoExterno = fecEnvioAbogadoExterno; }
    public Double getValPretensiones() { return valPretensiones; }
    public void setValPretensiones(Double valPretensiones) { this.valPretensiones = valPretensiones; }
    public Double getValProvision() { return valProvision; }
    public void setValProvision(Double valProvision) { this.valProvision = valProvision; }
    public Double getValContingencia() { return valContingencia; }
    public void setValContingencia(Double valContingencia) { this.valContingencia = valContingencia; }
    public String getCastigado() { return castigado; }
    public void setCastigado(String castigado) { this.castigado = castigado; }
    public String getCalificacionRiesgo() { return calificacionRiesgo; }
    public void setCalificacionRiesgo(String calificacionRiesgo) { this.calificacionRiesgo = calificacionRiesgo; }
    public Double getIndice() { return indice; }
    public void setIndice(Double indice) { this.indice = indice; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
    public String getEstadoInventario() { return estadoInventario; }
    public void setEstadoInventario(String estadoInventario) { this.estadoInventario = estadoInventario; }
    public LocalDate getFecEstadoProceso() { return fecEstadoProceso; }
    public void setFecEstadoProceso(LocalDate fecEstadoProceso) { this.fecEstadoProceso = fecEstadoProceso; }
    public LocalDate getFecAdmisionConcursal() { return fecAdmisionConcursal; }
    public void setFecAdmisionConcursal(LocalDate fecAdmisionConcursal) { this.fecAdmisionConcursal = fecAdmisionConcursal; }
    public String getEntidadEncargada() { return entidadEncargada; }
    public void setEntidadEncargada(String entidadEncargada) { this.entidadEncargada = entidadEncargada; }
    public String getNumExpediente() { return numExpediente; }
    public void setNumExpediente(String numExpediente) { this.numExpediente = numExpediente; }
    public Double getValCertificacionCartera() { return valCertificacionCartera; }
    public void setValCertificacionCartera(Double valCertificacionCartera) { this.valCertificacionCartera = valCertificacionCartera; }
    public String getJuzgadoInicial() { return juzgadoInicial; }
    public void setJuzgadoInicial(String juzgadoInicial) { this.juzgadoInicial = juzgadoInicial; }
    public String getJuzgadoActual() { return juzgadoActual; }
    public void setJuzgadoActual(String juzgadoActual) { this.juzgadoActual = juzgadoActual; }
    public String getNumProceso() { return numProceso; }
    public void setNumProceso(String numProceso) { this.numProceso = numProceso; }
    public String getEstadoRama() { return estadoRama; }
    public void setEstadoRama(String estadoRama) { this.estadoRama = estadoRama; }
    public String getNumEkogui() { return numEkogui; }
    public void setNumEkogui(String numEkogui) { this.numEkogui = numEkogui; }
    public LocalDate getFecMandamientoAdmision() { return fecMandamientoAdmision; }
    public void setFecMandamientoAdmision(LocalDate fecMandamientoAdmision) { this.fecMandamientoAdmision = fecMandamientoAdmision; }
    public LocalDate getFecPresentacionDemanda() { return fecPresentacionDemanda; }
    public void setFecPresentacionDemanda(LocalDate fecPresentacionDemanda) { this.fecPresentacionDemanda = fecPresentacionDemanda; }
    public String getAbogadoInterno() { return abogadoInterno; }
    public void setAbogadoInterno(String abogadoInterno) { this.abogadoInterno = abogadoInterno; }
    public Map<String, Object> getCamposDinamicos() { return camposDinamicos; }
    public void setCamposDinamicos(Map<String, Object> camposDinamicos) { this.camposDinamicos = camposDinamicos; }
}