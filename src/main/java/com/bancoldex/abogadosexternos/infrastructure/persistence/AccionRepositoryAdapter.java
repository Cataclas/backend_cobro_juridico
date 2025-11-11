package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.Accion;
import com.bancoldex.abogadosexternos.domain.repositories.AccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class AccionRepositoryAdapter implements AccionRepository {

    @Autowired
    private AccionJpaRepository jpaRepository;

    @Override
    public Accion save(Accion accion) {
        return jpaRepository.save(accion);
    }

    @Override
    public Optional<Accion> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<Accion> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Page<Accion> findAll(Pageable pageable) {
        return jpaRepository.findAll(pageable);
    }

    @Override
    public List<Accion> findByActivo(String activo) {
        return jpaRepository.findByActivo(activo);
    }

    @Override
    public List<Accion> findByNombreContaining(String nombre) {
        return jpaRepository.findByNombreAccionContainingIgnoreCase(nombre);
    }

    @Override
    public void deleteById(String id) {
        jpaRepository.deleteById(id);
    }
}