package com.bancoldex.abogadosexternos.application.dtos;

import jakarta.validation.constraints.Size;

/**
 * DTO para actualizar Contraparte Caso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public class UpdateContraparteCasoDTO {

    @Size(max = 36, message = "El ID de la contraparte no puede exceder 36 caracteres")
    private String idContraparte;

    @Size(max = 36, message = "El ID del caso no puede exceder 36 caracteres")
    private String idCaso;

    // Getters y Setters
    public String getIdContraparte() { return idContraparte; }
    public void setIdContraparte(String idContraparte) { this.idContraparte = idContraparte; }

    public String getIdCaso() { return idCaso; }
    public void setIdCaso(String idCaso) { this.idCaso = idCaso; }
}