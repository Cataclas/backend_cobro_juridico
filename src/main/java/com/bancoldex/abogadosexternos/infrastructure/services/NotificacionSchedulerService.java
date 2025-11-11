package com.bancoldex.abogadosexternos.infrastructure.services;

import com.bancoldex.abogadosexternos.application.usecases.ProcesarNotificacionesUseCase;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class NotificacionSchedulerService {

    private final ProcesarNotificacionesUseCase procesarNotificacionesUseCase;

    public NotificacionSchedulerService(ProcesarNotificacionesUseCase procesarNotificacionesUseCase) {
        this.procesarNotificacionesUseCase = procesarNotificacionesUseCase;
    }

    @Scheduled(fixedRate = 3600000) // Cada hora
    public void procesarNotificacionesProgramadas() {
        procesarNotificacionesUseCase.procesarNotificacionesPendientes();
    }
}