package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.NotificacionParam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificacionParamJpaRepository extends JpaRepository<NotificacionParam, String> {
    List<NotificacionParam> findByActivo(String activo);
    List<NotificacionParam> findByIdCamposEtapaIni(String idCamposEtapaIni);
    List<NotificacionParam> findByTipoNotificacion(String tipoNotificacion);
    
    @Query("SELECT np FROM NotificacionParam np JOIN CampoEtapa ce ON np.idCamposEtapaIni = ce.idCampoEtapa WHERE ce.idEtapasTipoProceso = :idEtapasTipoProceso AND np.activo = 'S'")
    List<NotificacionParam> findByEtapaTipoProceso(@Param("idEtapasTipoProceso") String idEtapasTipoProceso);
}