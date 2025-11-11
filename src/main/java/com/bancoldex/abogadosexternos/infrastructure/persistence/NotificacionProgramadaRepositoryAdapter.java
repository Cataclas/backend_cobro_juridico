package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.NotificacionProgramada;
import com.bancoldex.abogadosexternos.domain.repositories.NotificacionProgramadaRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
public class NotificacionProgramadaRepositoryAdapter implements NotificacionProgramadaRepository {

    private final NotificacionProgramadaJpaRepository jpaRepository;

    public NotificacionProgramadaRepositoryAdapter(NotificacionProgramadaJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public NotificacionProgramada save(NotificacionProgramada notificacionProgramada) {
        return jpaRepository.save(notificacionProgramada);
    }

    @Override
    public Optional<NotificacionProgramada> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<NotificacionProgramada> findNotificacionesPendientes(LocalDateTime fechaLimite) {
        return jpaRepository.findNotificacionesPendientes(fechaLimite);
    }

    @Override
    public List<NotificacionProgramada> findByIdEtapaCaso(String idEtapaCaso) {
        return jpaRepository.findByIdEtapaCasoAndActivoOrderByFechaProgramadaAsc(idEtapaCaso, "S");
    }

    @Override
    @Transactional
    public void deleteByIdEtapaCaso(String idEtapaCaso) {
        jpaRepository.deleteByIdEtapaCaso(idEtapaCaso);
    }
}