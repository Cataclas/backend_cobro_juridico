package com.bancoldex.abogadosexternos.domain.repositories;

import com.bancoldex.abogadosexternos.domain.entities.NotificacionProgramada;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface NotificacionProgramadaRepository {
    
    NotificacionProgramada save(NotificacionProgramada notificacionProgramada);
    
    Optional<NotificacionProgramada> findById(String id);
    
    List<NotificacionProgramada> findNotificacionesPendientes(LocalDateTime fechaLimite);
    
    List<NotificacionProgramada> findByIdEtapaCaso(String idEtapaCaso);
    
    void deleteByIdEtapaCaso(String idEtapaCaso);
}