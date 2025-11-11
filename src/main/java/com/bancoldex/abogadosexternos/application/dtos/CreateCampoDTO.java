package com.bancoldex.abogadosexternos.application.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateCampoDTO {
    
    @NotBlank(message = "El nombre del campo es obligatorio")
    @Size(max = 100, message = "El nombre no puede exceder 100 caracteres")
    private String nombreCampo;

    @NotBlank(message = "El tipo de dato es obligatorio")
    @Size(max = 50, message = "El tipo de dato no puede exceder 50 caracteres")
    private String tipoDato;

    private Integer longitudMaxima;
    private String valoresPermitidos;

    // Getters y Setters
    public String getNombreCampo() { return nombreCampo; }
    public void setNombreCampo(String nombreCampo) { this.nombreCampo = nombreCampo; }

    public String getTipoDato() { return tipoDato; }
    public void setTipoDato(String tipoDato) { this.tipoDato = tipoDato; }

    public Integer getLongitudMaxima() { return longitudMaxima; }
    public void setLongitudMaxima(Integer longitudMaxima) { this.longitudMaxima = longitudMaxima; }

    public String getValoresPermitidos() { return valoresPermitidos; }
    public void setValoresPermitidos(String valoresPermitidos) { this.valoresPermitidos = valoresPermitidos; }
}