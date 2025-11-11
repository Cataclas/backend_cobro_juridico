package com.bancoldex.abogadosexternos.application.dtos;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/**
 * DTO para actualizar AvalistaCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public class UpdateAvalistaCasoDTO {

    @NotBlank(message = "El ID del avalista es obligatorio")
    @Size(max = 36, message = "El ID del avalista no puede exceder 36 caracteres")
    private String idAvalista;

    @NotBlank(message = "El ID del caso es obligatorio")
    @Size(max = 36, message = "El ID del caso no puede exceder 36 caracteres")
    private String idCaso;



    // Getters y Setters
    public String getIdAvalista() { return idAvalista; }
    public void setIdAvalista(String idAvalista) { this.idAvalista = idAvalista; }

    public String getIdCaso() { return idCaso; }
    public void setIdCaso(String idCaso) { this.idCaso = idCaso; }


}