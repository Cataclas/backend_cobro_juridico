package com.bancoldex.abogadosexternos.domain.repositories;

import com.bancoldex.abogadosexternos.domain.entities.EmpresaAsesora;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface EmpresaAsesoraRepository {
    EmpresaAsesora save(EmpresaAsesora empresaAsesora);
    Optional<EmpresaAsesora> findById(String id);
    List<EmpresaAsesora> findAll();
    Page<EmpresaAsesora> findAll(Pageable pageable);
    List<EmpresaAsesora> findByActivo(String activo);
    Optional<EmpresaAsesora> findByNumIdentificacion(String numIdentificacion);
    List<EmpresaAsesora> findByRazonSocialContaining(String razonSocial);
    void deleteById(String id);
}