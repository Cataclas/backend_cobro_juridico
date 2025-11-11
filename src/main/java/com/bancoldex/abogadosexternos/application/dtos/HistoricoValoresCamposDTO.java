package com.bancoldex.abogadosexternos.application.dtos;

import java.time.LocalDateTime;

public class HistoricoValoresCamposDTO {
    private String idHistorico;
    private String idValorCampoEtapa;
    private String valorAnterior;
    private String valorNuevo;
    private LocalDateTime fechaCambio;

    private String tipoOperacion;
    
    // Información enriquecida
    private String nombreCampo;
    private String nombreEtapa;
    private String numCaso;
    private String idCaso;
    private String idEtapaCaso;

    // Getters y Setters
    public String getIdHistorico() { return idHistorico; }
    public void setIdHistorico(String idHistorico) { this.idHistorico = idHistorico; }

    public String getIdValorCampoEtapa() { return idValorCampoEtapa; }
    public void setIdValorCampoEtapa(String idValorCampoEtapa) { this.idValorCampoEtapa = idValorCampoEtapa; }

    public String getValorAnterior() { return valorAnterior; }
    public void setValorAnterior(String valorAnterior) { this.valorAnterior = valorAnterior; }

    public String getValorNuevo() { return valorNuevo; }
    public void setValorNuevo(String valorNuevo) { this.valorNuevo = valorNuevo; }

    public LocalDateTime getFechaCambio() { return fechaCambio; }
    public void setFechaCambio(LocalDateTime fechaCambio) { this.fechaCambio = fechaCambio; }



    public String getTipoOperacion() { return tipoOperacion; }
    public void setTipoOperacion(String tipoOperacion) { this.tipoOperacion = tipoOperacion; }

    public String getNombreCampo() { return nombreCampo; }
    public void setNombreCampo(String nombreCampo) { this.nombreCampo = nombreCampo; }

    public String getNombreEtapa() { return nombreEtapa; }
    public void setNombreEtapa(String nombreEtapa) { this.nombreEtapa = nombreEtapa; }

    public String getNumCaso() { return numCaso; }
    public void setNumCaso(String numCaso) { this.numCaso = numCaso; }

    public String getIdCaso() { return idCaso; }
    public void setIdCaso(String idCaso) { this.idCaso = idCaso; }

    public String getIdEtapaCaso() { return idEtapaCaso; }
    public void setIdEtapaCaso(String idEtapaCaso) { this.idEtapaCaso = idEtapaCaso; }
}