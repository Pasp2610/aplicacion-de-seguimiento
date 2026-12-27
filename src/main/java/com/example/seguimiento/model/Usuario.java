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
public class Usuario {
    private int idUsuario;
    private List<Recomendacion>recomendacion;
    private double altura;
    private double peso;

}
