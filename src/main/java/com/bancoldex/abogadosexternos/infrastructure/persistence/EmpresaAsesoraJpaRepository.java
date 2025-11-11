package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.EmpresaAsesora;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmpresaAsesoraJpaRepository extends JpaRepository<EmpresaAsesora, String> {
    List<EmpresaAsesora> findByActivo(String activo);
    Optional<EmpresaAsesora> findByNumIdentificacion(String numIdentificacion);
    List<EmpresaAsesora> findByRazonSocialContainingIgnoreCase(String razonSocial);
}