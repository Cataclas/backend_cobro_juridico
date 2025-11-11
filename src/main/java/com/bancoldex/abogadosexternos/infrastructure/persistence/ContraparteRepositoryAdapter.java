package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.Contraparte;
import com.bancoldex.abogadosexternos.domain.repositories.ContraparteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adaptador del repositorio de Contraparte.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Component
public class ContraparteRepositoryAdapter implements ContraparteRepository {

    @Autowired
    private ContraparteJpaRepository contraparteJpaRepository;

    @Override
    public Contraparte save(Contraparte contraparte) {
        return contraparteJpaRepository.save(contraparte);
    }

    @Override
    public Optional<Contraparte> findById(String id) {
        return contraparteJpaRepository.findById(id);
    }

    @Override
    public List<Contraparte> findAll() {
        return contraparteJpaRepository.findAllActive();
    }

    @Override
    public Page<Contraparte> findAll(Pageable pageable) {
        return contraparteJpaRepository.findAll(pageable);
    }

    @Override
    public List<Contraparte> findByTipoIdentificacion(String tipoIdentificacion) {
        return contraparteJpaRepository.findByTipoIdentificacion(tipoIdentificacion);
    }

    @Override
    public Optional<Contraparte> findByNumIdentificacion(String numIdentificacion) {
        return contraparteJpaRepository.findByNumIdentificacion(numIdentificacion);
    }

    @Override
    public Optional<Contraparte> findByTipoIdentificacionAndNumIdentificacion(String tipoIdentificacion, String numIdentificacion) {
        return contraparteJpaRepository.findByTipoIdentificacionAndNumIdentificacion(tipoIdentificacion, numIdentificacion);
    }

    @Override
    public boolean existsById(String id) {
        return contraparteJpaRepository.existsById(id);
    }

    @Override
    public void deleteById(String id) {
        contraparteJpaRepository.deleteById(id);
    }
}