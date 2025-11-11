package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.Campo;
import com.bancoldex.abogadosexternos.domain.repositories.CampoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class CampoRepositoryAdapter implements CampoRepository {

    @Autowired
    private CampoJpaRepository jpaRepository;

    @Override
    public Campo save(Campo campo) {
        return jpaRepository.save(campo);
    }

    @Override
    public Optional<Campo> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<Campo> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Page<Campo> findAll(Pageable pageable) {
        return jpaRepository.findAll(pageable);
    }

    @Override
    public List<Campo> findByActivo(String activo) {
        return jpaRepository.findByActivo(activo);
    }

    @Override
    public List<Campo> findByTipoDato(String tipoDato) {
        return jpaRepository.findByTipoDato(tipoDato);
    }

    @Override
    public Optional<Campo> findByNombreCampo(String nombre) {
        return jpaRepository.findByNombreCampo(nombre);
    }

    @Override
    public Optional<Campo> findByCampoJsonAndActivo(String campoJson, String activo) {
        return jpaRepository.findByCampoJsonAndActivo(campoJson, activo);
    }

    @Override
    public List<Campo> findByCampoJsonIsNotNullAndActivo(String activo) {
        return jpaRepository.findByCampoJsonIsNotNullAndActivo(activo);
    }

    @Override
    public void deleteById(String id) {
        jpaRepository.deleteById(id);
    }
}