package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.EtapaCaso;
import com.bancoldex.abogadosexternos.domain.entities.NotificacionParam;
import com.bancoldex.abogadosexternos.domain.entities.NotificacionProgramada;
import com.bancoldex.abogadosexternos.domain.repositories.NotificacionParamRepository;
import com.bancoldex.abogadosexternos.domain.repositories.NotificacionProgramadaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class ProgramarNotificacionesUseCase {

    private final NotificacionProgramadaRepository notificacionProgramadaRepository;
    private final NotificacionParamRepository notificacionParamRepository;

    public ProgramarNotificacionesUseCase(NotificacionProgramadaRepository notificacionProgramadaRepository,
                                        NotificacionParamRepository notificacionParamRepository) {
        this.notificacionProgramadaRepository = notificacionProgramadaRepository;
        this.notificacionParamRepository = notificacionParamRepository;
    }

    public void programarNotificacionesParaEtapa(EtapaCaso etapaCaso, String usuarioCreacion) {
        // Limpiar notificaciones existentes
        notificacionProgramadaRepository.deleteByIdEtapaCaso(etapaCaso.getIdEtapaCaso());

        // Solo programar si la etapa está pendiente y tiene fecha de vencimiento
        if (!"PENDIENTE".equals(etapaCaso.getEstado()) || etapaCaso.getFechaVencimiento() == null) {
            return;
        }

        List<NotificacionParam> parametros = notificacionParamRepository.findByEtapaTipoProceso(etapaCaso.getIdEtapasTipoProceso());

        for (NotificacionParam param : parametros) {
            if (param.getFrecuenciaDias() != null && param.getFrecuenciaDias() > 0) {
                programarNotificacionesRecurrentes(etapaCaso, param, usuarioCreacion);
            } else {
                programarNotificacionUnica(etapaCaso, param, usuarioCreacion);
            }
        }
    }

    private void programarNotificacionesRecurrentes(EtapaCaso etapaCaso, NotificacionParam param, String usuarioCreacion) {
        LocalDateTime fechaInicio = etapaCaso.getFechaInicio() != null ? 
            etapaCaso.getFechaInicio().atStartOfDay() : LocalDateTime.now();
        LocalDateTime fechaVencimiento = etapaCaso.getFechaVencimiento().atStartOfDay();

        LocalDateTime fechaNotificacion = fechaInicio;
        while (fechaNotificacion.isBefore(fechaVencimiento)) {
            NotificacionProgramada notificacion = new NotificacionProgramada(
                UUID.randomUUID().toString(),
                etapaCaso.getIdEtapaCaso(),
                param.getIdNotificacionParam(),
                fechaNotificacion,
                usuarioCreacion
            );
            notificacionProgramadaRepository.save(notificacion);
            fechaNotificacion = fechaNotificacion.plusDays(param.getFrecuenciaDias());
        }
    }

    private void programarNotificacionUnica(EtapaCaso etapaCaso, NotificacionParam param, String usuarioCreacion) {
        LocalDateTime fechaVencimiento = etapaCaso.getFechaVencimiento().atStartOfDay();
        LocalDateTime fechaNotificacion = fechaVencimiento.minusDays(param.getDiasAntes() != null ? param.getDiasAntes() : 0);

        if (fechaNotificacion.isAfter(LocalDateTime.now())) {
            NotificacionProgramada notificacion = new NotificacionProgramada(
                UUID.randomUUID().toString(),
                etapaCaso.getIdEtapaCaso(),
                param.getIdNotificacionParam(),
                fechaNotificacion,
                usuarioCreacion
            );
            notificacionProgramadaRepository.save(notificacion);
        }
    }
}