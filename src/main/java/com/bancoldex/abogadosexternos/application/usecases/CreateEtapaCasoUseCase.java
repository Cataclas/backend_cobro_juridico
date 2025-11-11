package com.bancoldex.abogadosexternos.application.usecases;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.bancoldex.abogadosexternos.application.dtos.CreateEtapaCasoDTO;
import com.bancoldex.abogadosexternos.domain.entities.EtapaCaso;
import com.bancoldex.abogadosexternos.domain.repositories.EtapaCasoRepository;

@Service
public class CreateEtapaCasoUseCase {

    private final EtapaCasoRepository etapaCasoRepository;
    private final ProgramarNotificacionesUseCase programarNotificacionesUseCase;

    public CreateEtapaCasoUseCase(EtapaCasoRepository etapaCasoRepository, 
                                ProgramarNotificacionesUseCase programarNotificacionesUseCase) {
        this.etapaCasoRepository = etapaCasoRepository;
        this.programarNotificacionesUseCase = programarNotificacionesUseCase;
    }

    public String execute(CreateEtapaCasoDTO dto, String usuarioCreacion) {
        String id = UUID.randomUUID().toString();
        
        EtapaCaso etapaCaso = new EtapaCaso(
            id,
            dto.getIdEtapasTipoProceso(),
            dto.getIdCaso(),
            usuarioCreacion
        );
        
        etapaCaso.setFechaInicio(dto.getFechaInicio());
        etapaCaso.setFechaFin(dto.getFechaFin());
        etapaCaso.setFechaVencimiento(dto.getFechaVencimiento());
        etapaCaso.setEstado(dto.getEstado());
        etapaCaso.setObservacion(dto.getObservacion());
        
        etapaCasoRepository.save(etapaCaso);
        
        // Programar notificaciones para la nueva etapa
        programarNotificacionesUseCase.programarNotificacionesParaEtapa(etapaCaso, usuarioCreacion);
        
        return id;
    }
}