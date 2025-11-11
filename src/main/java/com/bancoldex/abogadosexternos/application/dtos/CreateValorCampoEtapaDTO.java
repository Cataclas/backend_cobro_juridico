package com.bancoldex.abogadosexternos.application.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateValorCampoEtapaDTO {
    
    @NotBlank(message = "El ID del caso es obligatorio")
    private String idCaso;

    @NotBlank(message = "El ID del campo etapa es obligatorio")
    private String idCamposEtapa;

    @Size(max = 4000, message = "El valor no puede exceder 4000 caracteres")
    private String valor;

    // Getters y Setters
    public String getIdCaso() { return idCaso; }
    public void setIdCaso(String idCaso) { this.idCaso = idCaso; }

    public String getIdCamposEtapa() { return idCamposEtapa; }
    public void setIdCamposEtapa(String idCamposEtapa) { this.idCamposEtapa = idCamposEtapa; }

    public String getValor() { return valor; }
    public void setValor(String valor) { this.valor = valor; }
}