package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.Juzgado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JuzgadoJpaRepository extends JpaRepository<Juzgado, String> {
    List<Juzgado> findByActivo(String activo);
    List<Juzgado> findByIdCiudad(String idCiudad);
    List<Juzgado> findByNombreJuzgadoContainingIgnoreCase(String nombre);
}