package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.Contrato;
import com.bancoldex.abogadosexternos.domain.repositories.ContratoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adaptador del repositorio de Contrato.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Component
public class ContratoRepositoryAdapter implements ContratoRepository {

    @Autowired
    private ContratoJpaRepository contratoJpaRepository;

    @Override
    public Contrato save(Contrato contrato) {
        return contratoJpaRepository.save(contrato);
    }

    @Override
    public Optional<Contrato> findById(String id) {
        return contratoJpaRepository.findById(id);
    }

    @Override
    public List<Contrato> findAll() {
        return contratoJpaRepository.findAll();
    }

    @Override
    public Page<Contrato> findByActivoOrderByFechaCreacionDesc(String activo, Pageable pageable) {
        return contratoJpaRepository.findByActivoOrderByFechaCreacionDesc(activo, pageable);
    }

    @Override
    public Optional<Contrato> findByNumContrato(String numContrato) {
        return contratoJpaRepository.findByNumContrato(numContrato);
    }

    @Override
    public List<Contrato> findByNumContratoContainingIgnoreCaseAndActivo(String numContrato, String activo) {
        return contratoJpaRepository.findByNumContratoContainingIgnoreCaseAndActivo(numContrato, activo);
    }

    @Override
    public boolean existsById(String id) {
        return contratoJpaRepository.existsById(id);
    }

    @Override
    public void deleteById(String id) {
        contratoJpaRepository.deleteById(id);
    }
}