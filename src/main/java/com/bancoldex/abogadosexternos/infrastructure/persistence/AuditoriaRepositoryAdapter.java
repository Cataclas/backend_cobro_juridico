package com.bancoldex.abogadosexternos.infrastructure.persistence;

import com.bancoldex.abogadosexternos.domain.entities.AuditoriaAplicacion;
import com.bancoldex.abogadosexternos.domain.repositories.AuditoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class AuditoriaRepositoryAdapter implements AuditoriaRepository {

    @Autowired
    private AuditoriaJpaRepository jpaRepository;

    @Override
    public AuditoriaAplicacion save(AuditoriaAplicacion auditoria) {
        if (auditoria.getIdAuditoria() == null) {
            auditoria.setIdAuditoria(UUID.randomUUID().toString());
        }
        return jpaRepository.save(auditoria);
    }

    @Override
    public Optional<AuditoriaAplicacion> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public Page<AuditoriaAplicacion> findAll(Pageable pageable) {
        return jpaRepository.findAll(pageable);
    }

    @Override
    public List<AuditoriaAplicacion> findByIdUsuario(String idUsuario) {
        return jpaRepository.findByIdUsuarioOrderByFecInicioDesc(idUsuario);
    }

    @Override
    public List<AuditoriaAplicacion> findByModulo(String modulo) {
        return jpaRepository.findByModuloOrderByFecInicioDesc(modulo);
    }

    @Override
    public List<AuditoriaAplicacion> findByFechaBetween(LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        return jpaRepository.findByFecInicioBetween(fechaInicio, fechaFin);
    }

    @Override
    public boolean existsById(String id) {
        return jpaRepository.existsById(id);
    }

    @Override
    public void deleteById(String id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public Page<AuditoriaAplicacion> findAll(Specification<AuditoriaAplicacion> spec, Pageable pageable) {
        return jpaRepository.findAll(spec, pageable);
    }

    @Override
    public long count() {
        return jpaRepository.count();
    }

    @Override
    public long countByExitoso(String exitoso) {
        return jpaRepository.countByExitoso(exitoso);
    }

    @Override
    public List<Object[]> findTopModulos() {
        return jpaRepository.findTopModulos();
    }

    @Override
    public List<Object[]> findTopAcciones() {
        return jpaRepository.findTopAcciones();
    }

    @Override
    public Double findAverageExecutionTime() {
        return jpaRepository.findAverageExecutionTime();
    }
}