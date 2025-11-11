package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.EtapaCaso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EtapaCasoJpaRepository extends JpaRepository<EtapaCaso, String> {
    List<EtapaCaso> findByActivo(String activo);
    List<EtapaCaso> findByIdCaso(String idCaso);
    List<EtapaCaso> findByEstado(String estado);
}