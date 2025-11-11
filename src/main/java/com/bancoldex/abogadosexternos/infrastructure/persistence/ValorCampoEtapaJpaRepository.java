package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.ValorCampoEtapa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ValorCampoEtapaJpaRepository extends JpaRepository<ValorCampoEtapa, String> {
    List<ValorCampoEtapa> findByActivo(String activo);
    List<ValorCampoEtapa> findByIdCaso(String idCaso);
    List<ValorCampoEtapa> findByIdCamposEtapa(String idCamposEtapa);
    Optional<ValorCampoEtapa> findByIdCasoAndIdCamposEtapa(String idCaso, String idCamposEtapa);
}