package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.Juzgado;
import com.bancoldex.abogadosexternos.domain.repositories.JuzgadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class JuzgadoRepositoryAdapter implements JuzgadoRepository {

    @Autowired
    private JuzgadoJpaRepository jpaRepository;

    @Override
    public Juzgado save(Juzgado juzgado) {
        return jpaRepository.save(juzgado);
    }

    @Override
    public Optional<Juzgado> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<Juzgado> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Page<Juzgado> findAll(Pageable pageable) {
        return jpaRepository.findAll(pageable);
    }

    @Override
    public List<Juzgado> findByActivo(String activo) {
        return jpaRepository.findByActivo(activo);
    }

    @Override
    public List<Juzgado> findByIdCiudad(String idCiudad) {
        return jpaRepository.findByIdCiudad(idCiudad);
    }

    @Override
    public List<Juzgado> findByNombreContaining(String nombre) {
        return jpaRepository.findByNombreJuzgadoContainingIgnoreCase(nombre);
    }

    @Override
    public void deleteById(String id) {
        jpaRepository.deleteById(id);
    }
}