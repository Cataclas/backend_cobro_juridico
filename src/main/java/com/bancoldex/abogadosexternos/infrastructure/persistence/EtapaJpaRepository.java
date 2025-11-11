package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.Etapa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EtapaJpaRepository extends JpaRepository<Etapa, String> {
    List<Etapa> findByActivo(String activo);
    Optional<Etapa> findByNombreEtapa(String nombre);
}