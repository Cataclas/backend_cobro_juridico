package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.TipoProceso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TipoProcesoJpaRepository extends JpaRepository<TipoProceso, String> {
    List<TipoProceso> findByActivo(String activo);
    Optional<TipoProceso> findByNombreTipoProceso(String nombre);
}