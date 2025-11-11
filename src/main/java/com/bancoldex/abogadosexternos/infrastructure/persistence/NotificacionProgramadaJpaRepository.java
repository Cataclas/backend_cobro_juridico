package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.NotificacionProgramada;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface NotificacionProgramadaJpaRepository extends JpaRepository<NotificacionProgramada, String> {

    @Query("SELECT n FROM NotificacionProgramada n WHERE n.fechaProgramada <= :fechaLimite " +
           "AND n.enviado = 'N' AND n.activo = 'S' AND n.intentos < 3")
    List<NotificacionProgramada> findNotificacionesPendientes(@Param("fechaLimite") LocalDateTime fechaLimite);

    List<NotificacionProgramada> findByIdEtapaCasoAndActivoOrderByFechaProgramadaAsc(String idEtapaCaso, String activo);

    void deleteByIdEtapaCaso(String idEtapaCaso);
}