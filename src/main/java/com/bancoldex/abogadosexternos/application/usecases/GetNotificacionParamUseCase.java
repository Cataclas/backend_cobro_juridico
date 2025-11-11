package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.NotificacionParamDTO;
import com.bancoldex.abogadosexternos.domain.entities.NotificacionParam;
import com.bancoldex.abogadosexternos.domain.repositories.NotificacionParamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GetNotificacionParamUseCase {

    @Autowired
    private NotificacionParamRepository notificacionParamRepository;

    public Optional<NotificacionParamDTO> findById(String id) {
        return notificacionParamRepository.findById(id)
                .filter(NotificacionParam::estaActivo)
                .map(this::convertToDTO);
    }

    public List<NotificacionParamDTO> findAll() {
        return notificacionParamRepository.findByActivo("S")
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Page<NotificacionParamDTO> findAll(Pageable pageable) {
        return notificacionParamRepository.findAll(pageable)
                .map(this::convertToDTO);
    }

    public List<NotificacionParamDTO> findByCampoEtapaIni(String idCamposEtapaIni) {
        return notificacionParamRepository.findByIdCamposEtapaIni(idCamposEtapaIni)
                .stream()
                .filter(NotificacionParam::estaActivo)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<NotificacionParamDTO> findByEtapaTipoProceso(String idEtapasTipoProceso) {
        return notificacionParamRepository.findByEtapaTipoProceso(idEtapasTipoProceso)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private NotificacionParamDTO convertToDTO(NotificacionParam entity) {
        NotificacionParamDTO dto = new NotificacionParamDTO();
        dto.setIdNotificacionParam(entity.getIdNotificacionParam());
        dto.setIdCamposEtapaIni(entity.getIdCamposEtapaIni());
        dto.setIdCamposEtapaFinFec(entity.getIdCamposEtapaFinFec());
        dto.setIdCamposEtapaFinAct(entity.getIdCamposEtapaFinAct());
        dto.setTipoNotificacion(entity.getTipoNotificacion());
        dto.setDiasAntes(entity.getDiasAntes());
        dto.setFrecuenciaDias(entity.getFrecuenciaDias());
        dto.setMensajeTemplate(entity.getMensajeTemplate());
        dto.setFechaCreacion(entity.getFechaCreacion());
        dto.setUsuarioCreacion(entity.getUsuarioCreacion());
        dto.setFechaModificacion(entity.getFechaModificacion());
        dto.setUsuarioModificacion(entity.getUsuarioModificacion());
        dto.setActivo(entity.getActivo());
        return dto;
    }
}