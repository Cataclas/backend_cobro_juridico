package com.bancoldex.abogadosexternos.domain.repositories;

import com.bancoldex.abogadosexternos.domain.entities.Parametro;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface ParametroRepository {
    Parametro save(Parametro parametro);
    Optional<Parametro> findById(String id);
    List<Parametro> findAll();
    Page<Parametro> findAll(Pageable pageable);
    List<Parametro> findByActivo(String activo);
    List<Parametro> findByCategoria(String categoria);
    Optional<Parametro> findByCategoriaAndNombreParametro(String categoria, String nombre);
    void deleteById(String id);
}