package com.bancoldex.abogadosexternos.domain.repositories;

import com.bancoldex.abogadosexternos.domain.entities.HistoricoValoresCampos;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface HistoricoValoresCamposRepository {
    HistoricoValoresCampos save(HistoricoValoresCampos historico);
    Optional<HistoricoValoresCampos> findById(String id);
    List<HistoricoValoresCampos> findAll();
    Page<HistoricoValoresCampos> findAll(Pageable pageable);
    List<HistoricoValoresCampos> findByIdValor(String idValor);
    List<HistoricoValoresCampos> findByIdValorOrderByFechaCambioDesc(String idValor);
    Page<HistoricoValoresCampos> findByIdValorOrderByFechaCambioDesc(String idValor, Pageable pageable);
    Page<HistoricoValoresCampos> findAllByActivoOrderByFechaCambioDesc(String activo, Pageable pageable);
}