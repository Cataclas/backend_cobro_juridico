package com.bancoldex.abogadosexternos.application.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * DTO para Contraparte.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public class ContraparteDTO {

    private String idContraparte;

    @NotBlank(message = "El tipo de identificación es obligatorio")
    @Pattern(regexp = "^(CC|NIT|CE|PP)$", message = "Tipo de identificación debe ser: CC, NIT, CE o PP")
    private String tipoIdentificacion;

    @NotBlank(message = "El número de identificación es obligatorio")
    @Size(max = 20, message = "El número de identificación no puede exceder 20 caracteres")
    private String numIdentificacion;

    @Size(max = 200, message = "La razón social no puede exceder 200 caracteres")
    private String razonSocial;

    @Size(max = 200, message = "El nombre completo no puede exceder 200 caracteres")
    private String nombreCompleto;



    // Getters y Setters
    public String getIdContraparte() { return idContraparte; }
    public void setIdContraparte(String idContraparte) { this.idContraparte = idContraparte; }

    public String getTipoIdentificacion() { return tipoIdentificacion; }
    public void setTipoIdentificacion(String tipoIdentificacion) { this.tipoIdentificacion = tipoIdentificacion; }

    public String getNumIdentificacion() { return numIdentificacion; }
    public void setNumIdentificacion(String numIdentificacion) { this.numIdentificacion = numIdentificacion; }

    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }


}