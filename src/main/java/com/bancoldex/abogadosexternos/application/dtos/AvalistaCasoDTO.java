package com.bancoldex.abogadosexternos.application.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO para AvalistaCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public class AvalistaCasoDTO {

    private String idAvalistasCaso;
    private String idAvalista;
    private String idCaso;

    private LocalDateTime fecCreacion;
    private String usuarioCreacion;
    private LocalDateTime fecModificacion;
    private String usuarioModificacion;
    private String activo;

    // Getters y Setters
    public String getIdAvalistasCaso() { return idAvalistasCaso; }
    public void setIdAvalistasCaso(String idAvalistasCaso) { this.idAvalistasCaso = idAvalistasCaso; }

    public String getIdAvalista() { return idAvalista; }
    public void setIdAvalista(String idAvalista) { this.idAvalista = idAvalista; }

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