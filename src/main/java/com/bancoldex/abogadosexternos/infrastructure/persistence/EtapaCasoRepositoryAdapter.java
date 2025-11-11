package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.EtapaCaso;
import com.bancoldex.abogadosexternos.domain.repositories.EtapaCasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class EtapaCasoRepositoryAdapter implements EtapaCasoRepository {

    @Autowired
    private EtapaCasoJpaRepository jpaRepository;

    @Override
    public EtapaCaso save(EtapaCaso etapaCaso) {
        return jpaRepository.save(etapaCaso);
    }

    @Override
    public Optional<EtapaCaso> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<EtapaCaso> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Page<EtapaCaso> findAll(Pageable pageable) {
        return jpaRepository.findAll(pageable);
    }

    @Override
    public List<EtapaCaso> findByActivo(String activo) {
        return jpaRepository.findByActivo(activo);
    }

    @Override
    public List<EtapaCaso> findByIdCaso(String idCaso) {
        return jpaRepository.findByIdCaso(idCaso);
    }

    @Override
    public List<EtapaCaso> findByEstado(String estado) {
        return jpaRepository.findByEstado(estado);
    }

    @Override
    public void deleteById(String id) {
        jpaRepository.deleteById(id);
    }
}