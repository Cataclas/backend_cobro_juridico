package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.EtapaTipoProceso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EtapaTipoProcesoJpaRepository extends JpaRepository<EtapaTipoProceso, String> {
    List<EtapaTipoProceso> findByActivo(String activo);
    List<EtapaTipoProceso> findByIdTipoProceso(String idTipoProceso);
    List<EtapaTipoProceso> findByIdEtapa(String idEtapa);
    List<EtapaTipoProceso> findByIdTipoProcesoOrderByOrden(String idTipoProceso);
    List<EtapaTipoProceso> findByIdTipoProcesoAndActivoOrderByOrden(String idTipoProceso, String activo);
}