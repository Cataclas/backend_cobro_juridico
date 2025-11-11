package com.bancoldex.abogadosexternos.application.usecases;

import com.bancoldex.abogadosexternos.domain.entities.EmpresaAsesora;
import com.bancoldex.abogadosexternos.domain.repositories.EmpresaAsesoraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeleteEmpresaAsesoraUseCase {

    @Autowired
    private EmpresaAsesoraRepository empresaAsesoraRepository;

    public void execute(String id, String usuarioModificacion) {
        EmpresaAsesora entity = empresaAsesoraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("EmpresaAsesora no encontrada"));

        entity.inactivar(usuarioModificacion);
        empresaAsesoraRepository.save(entity);
    }
}