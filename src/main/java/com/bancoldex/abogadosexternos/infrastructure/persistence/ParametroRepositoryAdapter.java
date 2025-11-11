package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.Parametro;
import com.bancoldex.abogadosexternos.domain.repositories.ParametroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ParametroRepositoryAdapter implements ParametroRepository {

    @Autowired
    private ParametroJpaRepository jpaRepository;

    @Override
    public Parametro save(Parametro parametro) {
        return jpaRepository.save(parametro);
    }

    @Override
    public Optional<Parametro> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<Parametro> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Page<Parametro> findAll(Pageable pageable) {
        return jpaRepository.findAll(pageable);
    }

    @Override
    public List<Parametro> findByActivo(String activo) {
        return jpaRepository.findByActivo(activo);
    }

    @Override
    public List<Parametro> findByCategoria(String categoria) {
        return jpaRepository.findByCategoria(categoria);
    }

    @Override
    public Optional<Parametro> findByCategoriaAndNombreParametro(String categoria, String nombre) {
        return jpaRepository.findByCategoriaAndNombreParametro(categoria, nombre);
    }

    @Override
    public void deleteById(String id) {
        jpaRepository.deleteById(id);
    }
}