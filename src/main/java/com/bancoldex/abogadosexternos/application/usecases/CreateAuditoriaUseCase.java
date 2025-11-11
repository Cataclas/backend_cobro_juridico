package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CreateAuditoriaDTO;
import com.bancoldex.abogadosexternos.domain.entities.AuditoriaAplicacion;
import com.bancoldex.abogadosexternos.domain.repositories.AuditoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CreateAuditoriaUseCase {

    @Autowired
    private AuditoriaRepository auditoriaRepository;

    public String execute(CreateAuditoriaDTO dto) {
        AuditoriaAplicacion auditoria = new AuditoriaAplicacion(
            dto.getEndpoint(),
            dto.getMetodoHttp(),
            dto.getIdUsuario(),
            dto.getIpUsuario(),
            dto.getAccion(),
            dto.getModulo()
        );
        
        auditoria.setIdAuditoria(UUID.randomUUID().toString());
        
        return auditoriaRepository.save(auditoria).getIdAuditoria();
    }
}