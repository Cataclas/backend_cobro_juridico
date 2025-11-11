package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CreateNotificacionParamDTO;
import com.bancoldex.abogadosexternos.domain.entities.NotificacionParam;
import com.bancoldex.abogadosexternos.domain.repositories.NotificacionParamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CreateNotificacionParamUseCase {

    @Autowired
    private NotificacionParamRepository notificacionParamRepository;

    public String execute(CreateNotificacionParamDTO dto, String usuarioCreacion) {
        String id = UUID.randomUUID().toString();
        
        NotificacionParam notificacionParam = new NotificacionParam(
            id,
            dto.getIdCamposEtapaIni(),
            dto.getIdCamposEtapaFinFec(),
            dto.getIdCamposEtapaFinAct(),
            dto.getTipoNotificacion(),
            usuarioCreacion
        );
        
        notificacionParam.setDiasAntes(dto.getDiasAntes());
        notificacionParam.setFrecuenciaDias(dto.getFrecuenciaDias());
        notificacionParam.setMensajeTemplate(dto.getMensajeTemplate());
        
        notificacionParamRepository.save(notificacionParam);
        return id;
    }
}