package com.example.seguimiento.service;

import com.example.seguimiento.model.Usuario;
import org.springframework.data.repository.ListCrudRepository;

public interface UsuarioRepository extends ListCrudRepository<Usuario, Integer> {
    String getUserById(String id);

}
