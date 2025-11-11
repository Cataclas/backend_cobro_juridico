package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.NotificacionParam;
import com.bancoldex.abogadosexternos.domain.repositories.NotificacionParamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeleteNotificacionParamUseCase {

    @Autowired
    private NotificacionParamRepository notificacionParamRepository;

    public void execute(String id, String usuarioModificacion) {
        NotificacionParam entity = notificacionParamRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("NotificacionParam no encontrada"));

        entity.inactivar(usuarioModificacion);
        notificacionParamRepository.save(entity);
    }
}