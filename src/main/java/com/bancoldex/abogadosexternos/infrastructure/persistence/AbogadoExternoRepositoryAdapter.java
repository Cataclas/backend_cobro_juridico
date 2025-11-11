package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.AbogadoExterno;
import com.bancoldex.abogadosexternos.domain.entities.AbogadoExternoConUsuario;
import com.bancoldex.abogadosexternos.domain.repositories.AbogadoExternoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adaptador del repositorio de AbogadoExterno.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Component
public class AbogadoExternoRepositoryAdapter implements AbogadoExternoRepository {

    private final AbogadoExternoJpaRepository jpaRepository;

    @Autowired
    public AbogadoExternoRepositoryAdapter(AbogadoExternoJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public AbogadoExterno save(AbogadoExterno abogadoExterno) {
        return jpaRepository.save(abogadoExterno);
    }

    @Override
    public Optional<AbogadoExterno> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<AbogadoExterno> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Page<AbogadoExterno> findAll(Pageable pageable) {
        return jpaRepository.findAll(pageable);
    }

    @Override
    public List<AbogadoExterno> findByActivo(String activo) {
        return jpaRepository.findByActivo(activo);
    }

    @Override
    public Optional<AbogadoExterno> findByNumIdentificacion(String numIdentificacion) {
        return jpaRepository.findByNumIdentificacion(numIdentificacion);
    }

    @Override
    public Optional<AbogadoExterno> findByNumTarjetaProfesional(String numTarjetaProfesional) {
        return jpaRepository.findByNumTarjetaProfesional(numTarjetaProfesional);
    }

    @Override
    public Optional<AbogadoExterno> findByIdUsuario(String idUsuario) {
        return jpaRepository.findByIdUsuario(idUsuario);
    }

    @Override
    public boolean existsByNumIdentificacion(String numIdentificacion) {
        return jpaRepository.existsByNumIdentificacion(numIdentificacion);
    }

    @Override
    public boolean existsByNumTarjetaProfesional(String numTarjetaProfesional) {
        return jpaRepository.existsByNumTarjetaProfesional(numTarjetaProfesional);
    }

    @Override
    public long count() {
        return jpaRepository.count();
    }

    @Override
    public void deleteById(String id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public Optional<AbogadoExternoConUsuario> findByIdWithUsuario(String id) {
        return jpaRepository.findByIdWithUsuario(id);
    }
}