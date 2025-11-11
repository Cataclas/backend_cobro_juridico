package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.NotificacionParamDTO;
import com.bancoldex.abogadosexternos.domain.entities.NotificacionParam;
import com.bancoldex.abogadosexternos.domain.repositories.NotificacionParamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UpdateNotificacionParamUseCase {

    @Autowired
    private NotificacionParamRepository notificacionParamRepository;

    public void execute(String id, NotificacionParamDTO dto, String usuarioModificacion) {
        NotificacionParam entity = notificacionParamRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("NotificacionParam no encontrada"));

        entity.setIdCamposEtapaIni(dto.getIdCamposEtapaIni());
        entity.setIdCamposEtapaFinFec(dto.getIdCamposEtapaFinFec());
        entity.setIdCamposEtapaFinAct(dto.getIdCamposEtapaFinAct());
        entity.setTipoNotificacion(dto.getTipoNotificacion());
        entity.setDiasAntes(dto.getDiasAntes());
        entity.setFrecuenciaDias(dto.getFrecuenciaDias());
        entity.setMensajeTemplate(dto.getMensajeTemplate());
        entity.actualizar(usuarioModificacion);

        notificacionParamRepository.save(entity);
    }
}