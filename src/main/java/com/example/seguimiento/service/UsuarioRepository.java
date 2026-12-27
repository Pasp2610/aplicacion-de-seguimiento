package com.example.seguimiento.service;

import com.example.seguimiento.model.Usuario;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.ListCrudRepository;

import java.util.List;

public interface UsuarioRepository extends ListCrudRepository<Usuario, Integer> {
    @Query("SELECT * FROM usuario WHERE peso > :peso")
    List<Usuario>buscarPorPeso(double peso);

}
