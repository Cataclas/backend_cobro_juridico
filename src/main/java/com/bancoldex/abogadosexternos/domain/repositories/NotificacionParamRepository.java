package com.bancoldex.abogadosexternos.domain.repositories;

import com.bancoldex.abogadosexternos.domain.entities.NotificacionParam;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface NotificacionParamRepository {
    NotificacionParam save(NotificacionParam notificacionParam);
    Optional<NotificacionParam> findById(String id);
    List<NotificacionParam> findAll();
    Page<NotificacionParam> findAll(Pageable pageable);
    List<NotificacionParam> findByActivo(String activo);
    List<NotificacionParam> findByIdCamposEtapaIni(String idCamposEtapaIni);
    List<NotificacionParam> findByTipoNotificacion(String tipoNotificacion);
    List<NotificacionParam> findByEtapaTipoProceso(String idEtapasTipoProceso);
    void deleteById(String id);
}