package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.HistoricoValoresCampos;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HistoricoValoresCamposJpaRepository extends JpaRepository<HistoricoValoresCampos, String> {
    List<HistoricoValoresCampos> findByIdValor(String idValor);
    List<HistoricoValoresCampos> findByIdValorOrderByFechaCambioDesc(String idValor);
    Page<HistoricoValoresCampos> findByIdValorOrderByFechaCambioDesc(String idValor, Pageable pageable);
    
    @Query("SELECT h FROM HistoricoValoresCampos h JOIN ValorCampoEtapa v ON h.idValor = v.idValor " +
           "WHERE v.idCaso = :idCaso ORDER BY h.fechaCambio DESC")
    List<HistoricoValoresCampos> findByCasoOrderByFechaCambioDesc(@Param("idCaso") String idCaso);
    
    Page<HistoricoValoresCampos> findAllByActivoOrderByFechaCambioDesc(String activo, Pageable pageable);
}