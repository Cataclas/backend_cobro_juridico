package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.DocumentoEtapa;
import com.bancoldex.abogadosexternos.domain.repositories.DocumentoEtapaRepository;
import com.bancoldex.abogadosexternos.infrastructure.services.S3Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

//@Service
public class DownloadDocumentoEtapaUseCase {

    @Autowired
    private DocumentoEtapaRepository documentoEtapaRepository;

    @Autowired
    private S3Service s3Service;

    public DocumentoDownloadInfo execute(String idDocumento) {
        // Buscar documento en base de datos
        DocumentoEtapa documento = documentoEtapaRepository.findById(idDocumento)
                .orElseThrow(() -> new RuntimeException("Documento no encontrado"));

        if (!"S".equals(documento.getActivo())) {
            throw new RuntimeException("El documento no está activo");
        }

        // Descargar archivo de S3
        org.springframework.core.io.Resource recurso = s3Service.downloadFile(documento.getUrlS3());

        return new DocumentoDownloadInfo(
                documento.getNombreDocumento(),
                recurso,
                documento.getTipoDocumento(),
                documento.getTamanioArchivo()
        );
    }

    public static class DocumentoDownloadInfo {
        private final String nombreArchivo;
        private final org.springframework.core.io.Resource recurso;
        private final String tipoDocumento;
        private final Long tamanio;

        public DocumentoDownloadInfo(String nombreArchivo, org.springframework.core.io.Resource recurso, String tipoDocumento, Long tamanio) {
            this.nombreArchivo = nombreArchivo;
            this.recurso = recurso;
            this.tipoDocumento = tipoDocumento;
            this.tamanio = tamanio;
        }

        public String getNombreArchivo() { return nombreArchivo; }
        public org.springframework.core.io.Resource getRecurso() { return recurso; }
        public String getTipoDocumento() { return tipoDocumento; }
        public Long getTamanio() { return tamanio; }
    }
}