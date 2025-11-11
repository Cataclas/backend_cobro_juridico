package com.bancoldex.abogadosexternos.domain.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "notificaciones_param")
public class NotificacionParam {

    @Id
    @Column(name = "id_notificacion_param", length = 36)
    private String idNotificacionParam;

    @Column(name = "id_campos_etapa_ini", length = 36, nullable = false)
    private String idCamposEtapaIni;

    @Column(name = "id_campos_etapa_fin_fec", length = 36, nullable = false)
    private String idCamposEtapaFinFec;

    @Column(name = "id_campos_etapa_fin_act", length = 36, nullable = false)
    private String idCamposEtapaFinAct;

    @Column(name = "tipo_notificacion", length = 50, nullable = false)
    private String tipoNotificacion;

    @Column(name = "dias_antes")
    private Integer diasAntes = 0;

    @Column(name = "frecuencia_dias")
    private Integer frecuenciaDias;

    @Column(name = "mensaje_template", columnDefinition = "VARCHAR2(4000)")
    private String mensajeTemplate;

    @Column(name = "fec_creacion", nullable = false)
    private LocalDate fechaCreacion;

    @Column(name = "usuario_creacion", length = 50, nullable = false)
    private String usuarioCreacion;

    @Column(name = "fec_modificacion")
    private LocalDate fechaModificacion;

    @Column(name = "usuario_modificacion", length = 50)
    private String usuarioModificacion;

    @Column(name = "activo", columnDefinition = "CHAR(1) DEFAULT 'S'")
    private String activo = "S";

    public NotificacionParam() {}

    public NotificacionParam(String idNotificacionParam, String idCamposEtapaIni, String idCamposEtapaFinFec, 
                           String idCamposEtapaFinAct, String tipoNotificacion, String usuarioCreacion) {
        this.idNotificacionParam = idNotificacionParam;
        this.idCamposEtapaIni = idCamposEtapaIni;
        this.idCamposEtapaFinFec = idCamposEtapaFinFec;
        this.idCamposEtapaFinAct = idCamposEtapaFinAct;
        this.tipoNotificacion = tipoNotificacion;
        this.usuarioCreacion = usuarioCreacion;
        this.fechaCreacion = LocalDate.now();
    }

    public void actualizar(String usuarioModificacion) {
        this.usuarioModificacion = usuarioModificacion;
        this.fechaModificacion = LocalDate.now();
    }

    public void inactivar(String usuarioModificacion) {
        this.activo = "N";
        actualizar(usuarioModificacion);
    }

    public boolean estaActivo() {
        return "S".equals(this.activo);
    }

    // Getters y Setters
    public String getIdNotificacionParam() { return idNotificacionParam; }
    public void setIdNotificacionParam(String idNotificacionParam) { this.idNotificacionParam = idNotificacionParam; }

    public String getIdCamposEtapaIni() { return idCamposEtapaIni; }
    public void setIdCamposEtapaIni(String idCamposEtapaIni) { this.idCamposEtapaIni = idCamposEtapaIni; }

    public String getIdCamposEtapaFinFec() { return idCamposEtapaFinFec; }
    public void setIdCamposEtapaFinFec(String idCamposEtapaFinFec) { this.idCamposEtapaFinFec = idCamposEtapaFinFec; }

    public String getIdCamposEtapaFinAct() { return idCamposEtapaFinAct; }
    public void setIdCamposEtapaFinAct(String idCamposEtapaFinAct) { this.idCamposEtapaFinAct = idCamposEtapaFinAct; }

    public String getTipoNotificacion() { return tipoNotificacion; }
    public void setTipoNotificacion(String tipoNotificacion) { this.tipoNotificacion = tipoNotificacion; }

    public Integer getDiasAntes() { return diasAntes; }
    public void setDiasAntes(Integer diasAntes) { this.diasAntes = diasAntes; }

    public Integer getFrecuenciaDias() { return frecuenciaDias; }
    public void setFrecuenciaDias(Integer frecuenciaDias) { this.frecuenciaDias = frecuenciaDias; }

    public String getMensajeTemplate() { return mensajeTemplate; }
    public void setMensajeTemplate(String mensajeTemplate) { this.mensajeTemplate = mensajeTemplate; }

    public LocalDate getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDate fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public String getUsuarioCreacion() { return usuarioCreacion; }
    public void setUsuarioCreacion(String usuarioCreacion) { this.usuarioCreacion = usuarioCreacion; }

    public LocalDate getFechaModificacion() { return fechaModificacion; }
    public void setFechaModificacion(LocalDate fechaModificacion) { this.fechaModificacion = fechaModificacion; }

    public String getUsuarioModificacion() { return usuarioModificacion; }
    public void setUsuarioModificacion(String usuarioModificacion) { this.usuarioModificacion = usuarioModificacion; }

    public String getActivo() { return activo; }
    public void setActivo(String activo) { this.activo = activo; }
}