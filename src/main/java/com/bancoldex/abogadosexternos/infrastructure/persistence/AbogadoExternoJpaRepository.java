package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.AbogadoExterno;
import com.bancoldex.abogadosexternos.domain.entities.AbogadoExternoConUsuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio JPA para AbogadoExterno.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Repository
public interface AbogadoExternoJpaRepository extends JpaRepository<AbogadoExterno, String> {
    
    List<AbogadoExterno> findByActivo(String activo);
    
    Optional<AbogadoExterno> findByNumIdentificacion(String numIdentificacion);
    
    Optional<AbogadoExterno> findByNumTarjetaProfesional(String numTarjetaProfesional);
    
    Optional<AbogadoExterno> findByIdUsuario(String idUsuario);
    
    boolean existsByNumIdentificacion(String numIdentificacion);
    
    boolean existsByNumTarjetaProfesional(String numTarjetaProfesional);
    
    @Query("SELECT a FROM AbogadoExterno a WHERE a.tipoIdentificacion = :tipo AND a.numIdentificacion = :numero")
    Optional<AbogadoExterno> findByTipoAndNumeroIdentificacion(@Param("tipo") String tipo, @Param("numero") String numero);
    
    @Query("SELECT new com.bancoldex.abogadosexternos.domain.entities.AbogadoExternoConUsuario(" +
           "a.idAbogadoExterno, a.numIdentificacion, a.genero, a.telefono, a.direccion, a.idCiudad, " +
           "CONCAT(u.nombres, ' ', u.apellidos), u.correoElectronico) " +
           "FROM AbogadoExterno a, Usuario u " +
           "WHERE a.idUsuario = u.idUsuario AND a.idAbogadoExterno = :id")
    Optional<AbogadoExternoConUsuario> findByIdWithUsuario(@Param("id") String id);
}