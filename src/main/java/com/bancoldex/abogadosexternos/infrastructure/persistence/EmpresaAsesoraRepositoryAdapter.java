package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.EmpresaAsesora;
import com.bancoldex.abogadosexternos.domain.repositories.EmpresaAsesoraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class EmpresaAsesoraRepositoryAdapter implements EmpresaAsesoraRepository {

    @Autowired
    private EmpresaAsesoraJpaRepository jpaRepository;

    @Override
    public EmpresaAsesora save(EmpresaAsesora empresaAsesora) {
        return jpaRepository.save(empresaAsesora);
    }

    @Override
    public Optional<EmpresaAsesora> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<EmpresaAsesora> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Page<EmpresaAsesora> findAll(Pageable pageable) {
        return jpaRepository.findAll(pageable);
    }

    @Override
    public List<EmpresaAsesora> findByActivo(String activo) {
        return jpaRepository.findByActivo(activo);
    }

    @Override
    public Optional<EmpresaAsesora> findByNumIdentificacion(String numIdentificacion) {
        return jpaRepository.findByNumIdentificacion(numIdentificacion);
    }

    @Override
    public List<EmpresaAsesora> findByRazonSocialContaining(String razonSocial) {
        return jpaRepository.findByRazonSocialContainingIgnoreCase(razonSocial);
    }

    @Override
    public void deleteById(String id) {
        jpaRepository.deleteById(id);
    }
}