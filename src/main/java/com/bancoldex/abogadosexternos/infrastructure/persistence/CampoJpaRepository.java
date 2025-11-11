package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.Campo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CampoJpaRepository extends JpaRepository<Campo, String> {
    List<Campo> findByActivo(String activo);
    List<Campo> findByTipoDato(String tipoDato);
    Optional<Campo> findByNombreCampo(String nombre);
    Optional<Campo> findByCampoJsonAndActivo(String campoJson, String activo);
    List<Campo> findByCampoJsonIsNotNullAndActivo(String activo);
}