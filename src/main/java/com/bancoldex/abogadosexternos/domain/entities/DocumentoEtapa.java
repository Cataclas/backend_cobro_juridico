package com.bancoldex.abogadosexternos.domain.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Entidad de dominio para DocumentoEtapa.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Entity
@Table(name = "documentos_etapa")
public class DocumentoEtapa {

    @Id
    @Column(name = "id_documento_etapa", length = 36)
    private String idDocumentoEtapa;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_etapa_caso", nullable = false)
    private EtapaCaso etapaCaso;

    @Column(name = "nombre_documento", length = 200, nullable = false)
    private String nombreDocumento;

    @Column(name = "tipo_documento", length = 50)
    private String tipoDocumento;

    @Column(name = "url_s3", length = 500)
    private String urlS3;

    @Column(name = "tamanio_archivo")
    private Long tamanioArchivo;

    @Column(name = "hash_archivo", length = 64)
    private String hashArchivo;

    @Column(name = "version")
    private Integer version = 1;

    // Campos de auditoría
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

    // Constructores
    public DocumentoEtapa() {}

    public DocumentoEtapa(String idDocumentoEtapa, String idEtapaCaso, String nombreDocumento, String usuarioCreacion) {
        this.idDocumentoEtapa = idDocumentoEtapa;
        this.nombreDocumento = nombreDocumento;
        this.usuarioCreacion = usuarioCreacion;
        this.fechaCreacion = LocalDate.now();
        this.activo = "S";
        // idEtapaCaso se establece a través de setEtapaCaso() después de la construcción
    }

    // Métodos de negocio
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
    public String getIdDocumentoEtapa() { return idDocumentoEtapa; }
    public void setIdDocumentoEtapa(String idDocumentoEtapa) { this.idDocumentoEtapa = idDocumentoEtapa; }

    public EtapaCaso getEtapaCaso() { return etapaCaso; }
    public void setEtapaCaso(EtapaCaso etapaCaso) { this.etapaCaso = etapaCaso; }

    public String getIdEtapaCaso() { 
        return etapaCaso != null ? etapaCaso.getIdEtapaCaso() : null; 
    }
    
    public void setIdEtapaCaso(String idEtapaCaso) { 
        // Este método se mantiene para compatibilidad con DTOs pero no hace nada
        // El valor se establece a través de setEtapaCaso()
    }

    public String getNombreDocumento() { return nombreDocumento; }
    public void setNombreDocumento(String nombreDocumento) { this.nombreDocumento = nombreDocumento; }

    public String getTipoDocumento() { return tipoDocumento; }
    public void setTipoDocumento(String tipoDocumento) { this.tipoDocumento = tipoDocumento; }

    public String getUrlS3() { return urlS3; }
    public void setUrlS3(String urlS3) { this.urlS3 = urlS3; }

    public Long getTamanioArchivo() { return tamanioArchivo; }
    public void setTamanioArchivo(Long tamanioArchivo) { this.tamanioArchivo = tamanioArchivo; }

    public String getHashArchivo() { return hashArchivo; }
    public void setHashArchivo(String hashArchivo) { this.hashArchivo = hashArchivo; }

    public Integer getVersion() { return version; }
    public void setVersion(Integer version) { this.version = version; }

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