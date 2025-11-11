package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.Avalista;
import com.bancoldex.abogadosexternos.domain.repositories.AvalistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adaptador del repositorio de Avalista.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Component
public class AvalistaRepositoryAdapter implements AvalistaRepository {

    @Autowired
    private AvalistaJpaRepository avalistaJpaRepository;

    @Override
    public Avalista save(Avalista avalista) {
        return avalistaJpaRepository.save(avalista);
    }

    @Override
    public Optional<Avalista> findById(String id) {
        return avalistaJpaRepository.findById(id);
    }

    @Override
    public List<Avalista> findAll() {
        return avalistaJpaRepository.findAllActive();
    }

    @Override
    public Page<Avalista> findAll(Pageable pageable) {
        return avalistaJpaRepository.findAll(pageable);
    }

    @Override
    public List<Avalista> findByTipoIdentificacion(String tipoIdentificacion) {
        return avalistaJpaRepository.findByTipoIdentificacion(tipoIdentificacion);
    }

    @Override
    public Optional<Avalista> findByNumIdentificacion(String numIdentificacion) {
        return avalistaJpaRepository.findByNumIdentificacion(numIdentificacion);
    }

    @Override
    public Optional<Avalista> findByTipoIdentificacionAndNumIdentificacion(String tipoIdentificacion, String numIdentificacion) {
        return avalistaJpaRepository.findByTipoIdentificacionAndNumIdentificacion(tipoIdentificacion, numIdentificacion);
    }

    @Override
    public boolean existsById(String id) {
        return avalistaJpaRepository.existsById(id);
    }

    @Override
    public void deleteById(String id) {
        avalistaJpaRepository.deleteById(id);
    }
}