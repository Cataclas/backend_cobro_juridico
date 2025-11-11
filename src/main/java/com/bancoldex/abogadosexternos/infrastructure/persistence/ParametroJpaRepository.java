package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.Parametro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ParametroJpaRepository extends JpaRepository<Parametro, String> {
    List<Parametro> findByActivo(String activo);
    List<Parametro> findByCategoria(String categoria);
    Optional<Parametro> findByCategoriaAndNombreParametro(String categoria, String nombre);
}