package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.Etapa;
import com.bancoldex.abogadosexternos.domain.repositories.EtapaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class EtapaRepositoryAdapter implements EtapaRepository {

    @Autowired
    private EtapaJpaRepository jpaRepository;

    @Override
    public Etapa save(Etapa etapa) {
        return jpaRepository.save(etapa);
    }

    @Override
    public Optional<Etapa> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<Etapa> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Page<Etapa> findAll(Pageable pageable) {
        return jpaRepository.findAll(pageable);
    }

    @Override
    public List<Etapa> findByActivo(String activo) {
        return jpaRepository.findByActivo(activo);
    }

    @Override
    public Optional<Etapa> findByNombreEtapa(String nombre) {
        return jpaRepository.findByNombreEtapa(nombre);
    }

    @Override
    public void deleteById(String id) {
        jpaRepository.deleteById(id);
    }
}