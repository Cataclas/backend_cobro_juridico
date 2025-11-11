package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.NotificacionParam;
import com.bancoldex.abogadosexternos.domain.repositories.NotificacionParamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class NotificacionParamRepositoryAdapter implements NotificacionParamRepository {

    @Autowired
    private NotificacionParamJpaRepository jpaRepository;

    @Override
    public NotificacionParam save(NotificacionParam notificacionParam) {
        return jpaRepository.save(notificacionParam);
    }

    @Override
    public Optional<NotificacionParam> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<NotificacionParam> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Page<NotificacionParam> findAll(Pageable pageable) {
        return jpaRepository.findAll(pageable);
    }

    @Override
    public List<NotificacionParam> findByActivo(String activo) {
        return jpaRepository.findByActivo(activo);
    }

    @Override
    public List<NotificacionParam> findByIdCamposEtapaIni(String idCamposEtapaIni) {
        return jpaRepository.findByIdCamposEtapaIni(idCamposEtapaIni);
    }

    @Override
    public List<NotificacionParam> findByTipoNotificacion(String tipoNotificacion) {
        return jpaRepository.findByTipoNotificacion(tipoNotificacion);
    }

    @Override
    public List<NotificacionParam> findByEtapaTipoProceso(String idEtapasTipoProceso) {
        return jpaRepository.findByEtapaTipoProceso(idEtapasTipoProceso);
    }

    @Override
    public void deleteById(String id) {
        jpaRepository.deleteById(id);
    }
}