package com.example.seguimiento.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class Usuario {
    @Id
    private int idUsuario;
    @Transient
    private List<Recomendacion>recomendacion;
    private double altura;
    private double peso;
    private Date fechaInicio;
    private Objetivo objetivo;

}
