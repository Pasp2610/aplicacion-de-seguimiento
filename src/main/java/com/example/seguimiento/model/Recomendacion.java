package com.example.seguimiento.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.MappedCollection;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Recomendacion {
    @Id
    private int idRecomendacion ;
    @MappedCollection(idColumn = "id_recomendacion", keyColumn = "posicion")
    private List<Alimentacion> alimentacion;
    @MappedCollection(idColumn = "id_recomendacion", keyColumn = "posicion")
    private List<Ejercicio> ejercicio;
    private Objetivo objetivo;
    private String nombre;


}
