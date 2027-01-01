package com.example.seguimiento.repository;

import com.example.seguimiento.model.Objetivo;
import com.example.seguimiento.model.Recomendacion;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.Repository;

import java.util.List;
import java.util.Optional;

public interface RecomendacionRepository extends Repository<Recomendacion, Integer> {

    @Query("SELECT * FROM recomendacion WHERE id_recomendacion = :id")
    Optional<Recomendacion> findById(int id);

    @Query("SELECT * FROM recomendacion")
    List<Recomendacion> findAll();

    @Query("SELECT * FROM recomendacion WHERE objetivo = :objetivo")
    List<Recomendacion> findByObjetivo(Objetivo objetivo);

    Recomendacion save( Recomendacion recomendacion);

}
