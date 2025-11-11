package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.Caso;
import com.bancoldex.abogadosexternos.domain.repositories.CasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adaptador del repositorio de Caso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Component
public class CasoRepositoryAdapter implements CasoRepository {

    @Autowired
    private CasoJpaRepository casoJpaRepository;

    @Override
    public Caso save(Caso caso) {
        return casoJpaRepository.save(caso);
    }

    @Override
    public Optional<Caso> findById(String id) {
        return casoJpaRepository.findById(id);
    }

    @Override
    public List<Caso> findAll() {
        return casoJpaRepository.findAllActive();
    }

    @Override
    public Page<Caso> findAll(Pageable pageable) {
        return casoJpaRepository.findAll(pageable);
    }

    @Override
    public List<Caso> findByIdAbogadoExterno(String idAbogadoExterno) {
        return casoJpaRepository.findByIdAbogadoExterno(idAbogadoExterno);
    }

    @Override
    public List<Caso> findByActivo(String activo) {
        return casoJpaRepository.findByActivo(activo);
    }

    @Override
    public Page<Caso> findByActivo(String activo, Pageable pageable) {
        return casoJpaRepository.findByActivo(activo, pageable);
    }

    @Override
    public Page<Caso> findWithFilters(Pageable pageable, String idAbogadoExterno, String borrador) {
        return casoJpaRepository.findWithFilters(pageable, idAbogadoExterno, borrador);
    }

    @Override
    public boolean existsById(String id) {
        return casoJpaRepository.existsById(id);
    }

    @Override
    public void deleteById(String id) {
        casoJpaRepository.deleteById(id);
    }
}