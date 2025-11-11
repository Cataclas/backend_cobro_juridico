package com.bancoldex.abogadosexternos.application.usecases;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bancoldex.abogadosexternos.application.dtos.CasoDTO;
import com.bancoldex.abogadosexternos.domain.entities.NotificacionProgramada;
import com.bancoldex.abogadosexternos.domain.repositories.NotificacionProgramadaRepository;
import com.bancoldex.abogadosexternos.infrastructure.clients.EmailServiceClient;

@Service
public class ProcesarNotificacionesUseCase {

    private final NotificacionProgramadaRepository notificacionProgramadaRepository;
    private final EmailServiceClient emailServiceClient;
    private final GetCasoUseCase getCasoUseCase;

    public ProcesarNotificacionesUseCase(NotificacionProgramadaRepository notificacionProgramadaRepository,
                                       EmailServiceClient emailServiceClient,
                                       GetCasoUseCase getCasoUseCase) {
        this.notificacionProgramadaRepository = notificacionProgramadaRepository;
        this.emailServiceClient = emailServiceClient;
        this.getCasoUseCase = getCasoUseCase;
    }

    public void procesarNotificacionesPendientes() {
        List<NotificacionProgramada> notificacionesPendientes = 
            notificacionProgramadaRepository.findNotificacionesPendientes(LocalDateTime.now());

        for (NotificacionProgramada notificacion : notificacionesPendientes) {
            procesarNotificacion(notificacion);
        }
    }

    private void procesarNotificacion(NotificacionProgramada notificacion) {
        try {
            CasoDTO caso = getCasoById(obtenerIdCasoDesdEtapa(notificacion.getIdEtapaCaso()));
            
            if (caso != null) {
                boolean enviado = emailServiceClient.enviarNotificacionCaso(
                    "abogado@example.com",
                    String.valueOf(caso.getNumCaso()),
                    "Abogado Externo"
                );

                if (enviado) {
                    notificacion.marcarComoEnviado();
                } else {
                    notificacion.incrementarIntentos();
                }
                notificacionProgramadaRepository.save(notificacion);
            }
        } catch (Exception e) {
            notificacion.incrementarIntentos();
            notificacionProgramadaRepository.save(notificacion);
        }
    }

    private String obtenerIdCasoDesdEtapa(String idEtapaCaso) {
        // Implementar lógica para obtener el ID del caso desde la etapa
        // Por ahora retornamos el mismo ID, pero debería consultarse la tabla etapas_casos
        return idEtapaCaso;
    }

    private CasoDTO getCasoById(String idCaso) {
        return getCasoUseCase.findById(idCaso).orElse(null);
    }
}