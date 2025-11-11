package com.bancoldex.abogadosexternos.domain.repositories;

import com.bancoldex.abogadosexternos.domain.entities.AuditoriaAplicacion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface AuditoriaRepository {
    AuditoriaAplicacion save(AuditoriaAplicacion auditoria);
    Optional<AuditoriaAplicacion> findById(String id);
    Page<AuditoriaAplicacion> findAll(Pageable pageable);
    Page<AuditoriaAplicacion> findAll(Specification<AuditoriaAplicacion> spec, Pageable pageable);
    List<AuditoriaAplicacion> findByIdUsuario(String idUsuario);
    List<AuditoriaAplicacion> findByModulo(String modulo);
    List<AuditoriaAplicacion> findByFechaBetween(LocalDateTime fechaInicio, LocalDateTime fechaFin);
    boolean existsById(String id);
    void deleteById(String id);
    
    // Métodos para estadísticas
    long count();
    long countByExitoso(String exitoso);
    List<Object[]> findTopModulos();
    List<Object[]> findTopAcciones();
    Double findAverageExecutionTime();
}