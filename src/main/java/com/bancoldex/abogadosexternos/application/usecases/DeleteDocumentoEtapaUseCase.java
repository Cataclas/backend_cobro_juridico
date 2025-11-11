package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.DocumentoEtapa;
import com.bancoldex.abogadosexternos.domain.repositories.DocumentoEtapaRepository;
import com.bancoldex.abogadosexternos.infrastructure.services.S3Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeleteDocumentoEtapaUseCase {

    @Autowired
    private DocumentoEtapaRepository documentoEtapaRepository;

    @Autowired
    private S3Service s3Service;

    public void execute(String id, String usuarioModificacion) {
        DocumentoEtapa entity = documentoEtapaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("DocumentoEtapa no encontrado"));

        try {
            // Eliminar archivo de S3 si existe
            if (entity.getUrlS3() != null && !entity.getUrlS3().isEmpty()) {
                s3Service.eliminarArchivo(entity.getUrlS3());
            }
        } catch (Exception e) {
            // Log error pero continúa con la eliminación lógica
            System.err.println("Error eliminando archivo de S3: " + e.getMessage());
        }

        // Inactivar en base de datos
        entity.inactivar(usuarioModificacion);
        documentoEtapaRepository.save(entity);
    }
}