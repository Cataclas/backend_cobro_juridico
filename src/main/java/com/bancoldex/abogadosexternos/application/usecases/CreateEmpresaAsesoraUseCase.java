package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.CreateEmpresaAsesoraDTO;
import com.bancoldex.abogadosexternos.domain.entities.EmpresaAsesora;
import com.bancoldex.abogadosexternos.domain.repositories.EmpresaAsesoraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CreateEmpresaAsesoraUseCase {

    @Autowired
    private EmpresaAsesoraRepository empresaAsesoraRepository;

    public String execute(CreateEmpresaAsesoraDTO dto, String usuarioCreacion) {
        String id = UUID.randomUUID().toString();
        
        EmpresaAsesora empresaAsesora = new EmpresaAsesora(
            id,
            dto.getTipoIdentificacion(),
            dto.getNumIdentificacion(),
            dto.getRazonSocial(),
            usuarioCreacion
        );
        
        empresaAsesoraRepository.save(empresaAsesora);
        return id;
    }
}