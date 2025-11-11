package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.CampoEtapa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CampoEtapaJpaRepository extends JpaRepository<CampoEtapa, String> {
    List<CampoEtapa> findByActivo(String activo);
    List<CampoEtapa> findByIdEtapasTipoProcesoOrderByOrden(String idEtapasTipoProceso);
    List<CampoEtapa> findByIdEtapasTipoProcesoAndActivoOrderByOrden(String idEtapasTipoProceso, String activo);
    List<CampoEtapa> findByIdCampo(String idCampo);
    
    @Query("SELECT ce FROM CampoEtapa ce JOIN Campo c ON ce.idCampo = c.idCampo WHERE c.nombreCampo = :nombreCampo AND ce.activo = :activo")
    Optional<CampoEtapa> findByNombreCampoAndActivo(@Param("nombreCampo") String nombreCampo, @Param("activo") String activo);
}