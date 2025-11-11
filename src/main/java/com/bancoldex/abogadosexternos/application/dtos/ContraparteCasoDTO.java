package com.bancoldex.abogadosexternos.application.dtos;

import java.time.LocalDateTime;

/**
 * DTO para Contraparte Caso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public class ContraparteCasoDTO {

    private String idContraparteCaso;
    private String idContraparte;
    private String idCaso;
    private LocalDateTime fecCreacion;
    private String usuarioCreacion;
    private LocalDateTime fecModificacion;
    private String usuarioModificacion;
    private String activo;

    // Getters y Setters
    public String getIdContraparteCaso() { return idContraparteCaso; }
    public void setIdContraparteCaso(String idContraparteCaso) { this.idContraparteCaso = idContraparteCaso; }

    public String getIdContraparte() { return idContraparte; }
    public void setIdContraparte(String idContraparte) { this.idContraparte = idContraparte; }

    public String getIdCaso() { return idCaso; }
    public void setIdCaso(String idCaso) { this.idCaso = idCaso; }

    public LocalDateTime getFecCreacion() { return fecCreacion; }
    public void setFecCreacion(LocalDateTime fecCreacion) { this.fecCreacion = fecCreacion; }

    public String getUsuarioCreacion() { return usuarioCreacion; }
    public void setUsuarioCreacion(String usuarioCreacion) { this.usuarioCreacion = usuarioCreacion; }

    public LocalDateTime getFecModificacion() { return fecModificacion; }
    public void setFecModificacion(LocalDateTime fecModificacion) { this.fecModificacion = fecModificacion; }

    public String getUsuarioModificacion() { return usuarioModificacion; }
    public void setUsuarioModificacion(String usuarioModificacion) { this.usuarioModificacion = usuarioModificacion; }

    public String getActivo() { return activo; }
    public void setActivo(String activo) { this.activo = activo; }
}