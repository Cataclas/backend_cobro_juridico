package com.bancoldex.abogadosexternos.domain.repositories;

import com.bancoldex.abogadosexternos.domain.entities.Juzgado;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface JuzgadoRepository {
    Juzgado save(Juzgado juzgado);
    Optional<Juzgado> findById(String id);
    List<Juzgado> findAll();
    Page<Juzgado> findAll(Pageable pageable);
    List<Juzgado> findByActivo(String activo);
    List<Juzgado> findByIdCiudad(String idCiudad);
    List<Juzgado> findByNombreContaining(String nombre);
    void deleteById(String id);
}