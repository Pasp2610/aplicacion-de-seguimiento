package com.example.seguimiento.model;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Alimentacion  {
    @Id
    private int idAlimentacion ;
    private String nombreAlimento;
    private  double calorias ;

}
