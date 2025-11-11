package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.AvalistaCaso;
import com.bancoldex.abogadosexternos.domain.repositories.AvalistaCasoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adaptador del repositorio de AvalistaCaso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Component
public class AvalistaCasoRepositoryAdapter implements AvalistaCasoRepository {

    @Autowired
    private AvalistaCasoJpaRepository avalistaCasoJpaRepository;

    @Override
    public AvalistaCaso save(AvalistaCaso avalistaCaso) {
        return avalistaCasoJpaRepository.save(avalistaCaso);
    }

    @Override
    public Optional<AvalistaCaso> findById(String id) {
        return avalistaCasoJpaRepository.findById(id);
    }

    @Override
    public List<AvalistaCaso> findAll() {
        return avalistaCasoJpaRepository.findAll();
    }

    @Override
    public Page<AvalistaCaso> findByActivoOrderByFecCreacionDesc(String activo, Pageable pageable) {
        return avalistaCasoJpaRepository.findByActivoOrderByFecCreacionDesc(activo, pageable);
    }

    @Override
    public List<AvalistaCaso> findByIdCaso(String idCaso) {
        return avalistaCasoJpaRepository.findByIdCaso(idCaso);
    }

    @Override
    public List<AvalistaCaso> findByIdAvalista(String idAvalista) {
        return avalistaCasoJpaRepository.findByIdAvalista(idAvalista);
    }

    @Override
    public Optional<AvalistaCaso> findByIdAvalistaAndIdCaso(String idAvalista, String idCaso) {
        return avalistaCasoJpaRepository.findByIdAvalistaAndIdCaso(idAvalista, idCaso);
    }

    @Override
    public boolean existsById(String id) {
        return avalistaCasoJpaRepository.existsById(id);
    }

    @Override
    public void deleteById(String id) {
        avalistaCasoJpaRepository.deleteById(id);
    }
}