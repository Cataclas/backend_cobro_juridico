package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.HistoricoValoresCampos;
import com.bancoldex.abogadosexternos.domain.repositories.HistoricoValoresCamposRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class HistoricoValoresCamposRepositoryAdapter implements HistoricoValoresCamposRepository {

    @Autowired
    private HistoricoValoresCamposJpaRepository jpaRepository;

    @Override
    public HistoricoValoresCampos save(HistoricoValoresCampos historico) {
        return jpaRepository.save(historico);
    }

    @Override
    public Optional<HistoricoValoresCampos> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<HistoricoValoresCampos> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Page<HistoricoValoresCampos> findAll(Pageable pageable) {
        return jpaRepository.findAll(pageable);
    }

    @Override
    public List<HistoricoValoresCampos> findByIdValor(String idValor) {
        return jpaRepository.findByIdValor(idValor);
    }

    @Override
    public List<HistoricoValoresCampos> findByIdValorOrderByFechaCambioDesc(String idValor) {
        return jpaRepository.findByIdValorOrderByFechaCambioDesc(idValor);
    }

    @Override
    public Page<HistoricoValoresCampos> findByIdValorOrderByFechaCambioDesc(String idValor, Pageable pageable) {
        return jpaRepository.findByIdValorOrderByFechaCambioDesc(idValor, pageable);
    }

    public List<HistoricoValoresCampos> findByCasoOrderByFechaCambioDesc(String idCaso) {
        return jpaRepository.findByCasoOrderByFechaCambioDesc(idCaso);
    }

    @Override
    public Page<HistoricoValoresCampos> findAllByActivoOrderByFechaCambioDesc(String activo, Pageable pageable) {
        return jpaRepository.findAllByActivoOrderByFechaCambioDesc(activo, pageable);
    }
}