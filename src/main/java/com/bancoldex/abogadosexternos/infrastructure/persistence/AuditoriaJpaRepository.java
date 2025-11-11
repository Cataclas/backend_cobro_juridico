package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.AuditoriaAplicacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AuditoriaJpaRepository extends JpaRepository<AuditoriaAplicacion, String>, JpaSpecificationExecutor<AuditoriaAplicacion> {
    
    List<AuditoriaAplicacion> findByIdUsuarioOrderByFecInicioDesc(String idUsuario);
    
    List<AuditoriaAplicacion> findByModuloOrderByFecInicioDesc(String modulo);
    
    @Query("SELECT a FROM AuditoriaAplicacion a WHERE a.fecInicio BETWEEN :fechaInicio AND :fechaFin ORDER BY a.fecInicio DESC")
    List<AuditoriaAplicacion> findByFecInicioBetween(@Param("fechaInicio") LocalDateTime fechaInicio, @Param("fechaFin") LocalDateTime fechaFin);
    
    long countByExitoso(String exitoso);
    
    @Query("SELECT a.modulo, COUNT(a) FROM AuditoriaAplicacion a GROUP BY a.modulo ORDER BY COUNT(a) DESC")
    List<Object[]> findTopModulos();
    
    @Query("SELECT a.accion, COUNT(a) FROM AuditoriaAplicacion a GROUP BY a.accion ORDER BY COUNT(a) DESC")
    List<Object[]> findTopAcciones();
    
    @Query("SELECT AVG(a.tiempoEjecucionMs) FROM AuditoriaAplicacion a WHERE a.tiempoEjecucionMs IS NOT NULL")
    Double findAverageExecutionTime();
}