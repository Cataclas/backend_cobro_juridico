package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.AuditoriaAplicacion;
import com.bancoldex.abogadosexternos.domain.repositories.AuditoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UpdateAuditoriaUseCase {

    @Autowired
    private AuditoriaRepository auditoriaRepository;

    public void finalizarAuditoria(String idAuditoria, Integer estadoRespuesta, String mensajeError) {
        AuditoriaAplicacion auditoria = auditoriaRepository.findById(idAuditoria)
                .orElseThrow(() -> new RuntimeException("Auditoría no encontrada"));
        
        auditoria.finalizar(estadoRespuesta);
        if (mensajeError != null) {
            auditoria.setMensajeError(mensajeError);
        }
        
        auditoriaRepository.save(auditoria);
    }

    public void finalizarAuditoria(String idAuditoria, Long tiempoEjecucionMs, Integer estadoRespuesta, String mensajeError) {
        AuditoriaAplicacion auditoria = auditoriaRepository.findById(idAuditoria)
                .orElseThrow(() -> new RuntimeException("Auditoría no encontrada"));
        
        auditoria.setTiempoEjecucionMs(tiempoEjecucionMs);
        auditoria.finalizar(estadoRespuesta);
        if (mensajeError != null) {
            auditoria.setMensajeError(mensajeError);
        }
        
        auditoriaRepository.save(auditoria);
    }
}