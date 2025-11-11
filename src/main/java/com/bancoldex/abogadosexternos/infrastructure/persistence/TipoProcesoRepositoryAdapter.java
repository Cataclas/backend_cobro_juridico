package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.TipoProceso;
import com.bancoldex.abogadosexternos.domain.repositories.TipoProcesoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class TipoProcesoRepositoryAdapter implements TipoProcesoRepository {

    @Autowired
    private TipoProcesoJpaRepository jpaRepository;

    @Override
    public TipoProceso save(TipoProceso tipoProceso) {
        return jpaRepository.save(tipoProceso);
    }

    @Override
    public Optional<TipoProceso> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<TipoProceso> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Page<TipoProceso> findAll(Pageable pageable) {
        return jpaRepository.findAll(pageable);
    }

    @Override
    public List<TipoProceso> findByActivo(String activo) {
        return jpaRepository.findByActivo(activo);
    }

    @Override
    public Optional<TipoProceso> findByNombreTipoProceso(String nombre) {
        return jpaRepository.findByNombreTipoProceso(nombre);
    }

    @Override
    public void deleteById(String id) {
        jpaRepository.deleteById(id);
    }
}