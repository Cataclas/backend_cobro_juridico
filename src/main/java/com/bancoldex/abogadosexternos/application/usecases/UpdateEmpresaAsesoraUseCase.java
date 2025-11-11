package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.application.dtos.EmpresaAsesoraDTO;
import com.bancoldex.abogadosexternos.domain.entities.EmpresaAsesora;
import com.bancoldex.abogadosexternos.domain.repositories.EmpresaAsesoraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UpdateEmpresaAsesoraUseCase {

    @Autowired
    private EmpresaAsesoraRepository empresaAsesoraRepository;

    public void execute(String id, EmpresaAsesoraDTO dto, String usuarioModificacion) {
        EmpresaAsesora entity = empresaAsesoraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("EmpresaAsesora no encontrada"));

        entity.setTipoIdentificacion(dto.getTipoIdentificacion());
        entity.setNumIdentificacion(dto.getNumIdentificacion());
        entity.setRazonSocial(dto.getRazonSocial());
        entity.actualizar(usuarioModificacion);

        empresaAsesoraRepository.save(entity);
    }
}