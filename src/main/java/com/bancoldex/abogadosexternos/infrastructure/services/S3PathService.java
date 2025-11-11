package com.bancoldex.abogadosexternos.infrastructure.services;

import com.bancoldex.abogadosexternos.infrastructure.persistence.S3PathQueryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class S3PathService {

    @Autowired
    private S3PathQueryRepository s3PathQueryRepository;

    public String buildS3Path(String idEtapaCaso, String fileName) {
        try {
            S3PathQueryRepository.S3PathData data = s3PathQueryRepository.getS3PathData(idEtapaCaso);
            
            String grupo = sanitizePath(data.grupo != null ? data.grupo : "SIN_GRUPO");
            String nombreAccion = sanitizePath(data.nombreAccion);
            String casoNumero = String.format("caso-%06d", data.numCaso);
            String nombreEtapa = sanitizePath(data.nombreEtapa);

            return String.format("%s/%s/%s/%s/%s", grupo, nombreAccion, casoNumero, nombreEtapa, fileName);

        } catch (Exception e) {
            throw new RuntimeException("Error construyendo path S3: " + e.getMessage(), e);
        }
    }

    /**
     * Sanitiza componentes del path S3 removiendo caracteres especiales
     */
    private String sanitizePath(String input) {
        if (input == null || input.trim().isEmpty()) {
            return "VACIO";
        }
        
        return input.trim()
                .toUpperCase()
                .replaceAll("[^A-Z0-9\\s]", "_")  // Reemplaza caracteres especiales con _
                .replaceAll("\\s+", "_")          // Reemplaza espacios con _
                .replaceAll("_{2,}", "_")         // Reemplaza múltiples _ consecutivos con uno solo
                .replaceAll("^_+|_+$", "");      // Remueve _ al inicio y final
    }


}