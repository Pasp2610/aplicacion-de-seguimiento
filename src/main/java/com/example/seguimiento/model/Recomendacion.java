package com.example.seguimiento.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Recomendacion {
    private int idRecomendacion ;
    private List<Alimentacion> alimentacion;
    private List<Ejercicio> ejercicio;
    private Objetivo objetivo;
    private String nombre;


}
