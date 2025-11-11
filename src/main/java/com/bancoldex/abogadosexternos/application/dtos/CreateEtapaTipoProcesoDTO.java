package com.bancoldex.abogadosexternos.application.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateEtapaTipoProcesoDTO {
    
    @NotBlank(message = "El ID de etapa es obligatorio")
    private String idEtapa;

    @NotBlank(message = "El ID de tipo de proceso es obligatorio")
    private String idTipoProceso;

    @NotNull(message = "El orden es obligatorio")
    private Integer orden;

    private Integer duracionDias;
    private String obligatoria = "S";

    // Getters y Setters
    public String getIdEtapa() { return idEtapa; }
    public void setIdEtapa(String idEtapa) { this.idEtapa = idEtapa; }

    public String getIdTipoProceso() { return idTipoProceso; }
    public void setIdTipoProceso(String idTipoProceso) { this.idTipoProceso = idTipoProceso; }

    public Integer getOrden() { return orden; }
    public void setOrden(Integer orden) { this.orden = orden; }

    public Integer getDuracionDias() { return duracionDias; }
    public void setDuracionDias(Integer duracionDias) { this.duracionDias = duracionDias; }

    public String getObligatoria() { return obligatoria; }
    public void setObligatoria(String obligatoria) { this.obligatoria = obligatoria; }
}