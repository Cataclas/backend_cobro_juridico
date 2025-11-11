package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.Accion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccionJpaRepository extends JpaRepository<Accion, String> {
    List<Accion> findByActivo(String activo);
    List<Accion> findByNombreAccionContainingIgnoreCase(String nombre);
}