package com.example.seguimiento.service;

import com.example.seguimiento.model.Errors;
import com.example.seguimiento.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
public class UsuarioService {
    private final  UsuarioRepository usuarioRepository;

    private Usuario usuario;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }
    public Usuario getUserById(int id){
        int validate= validateIdUser(id);
        return usuarioRepository.findById(validate)
                .orElseThrow(() -> new NoSuchElementException(
                        Errors.ERROR_USER_ID_NOT_FOUND.getError()));
    }


    private int validateIdUser(int id) {
        if (id== 0 ){
            throw new IllegalArgumentException(Errors.ERROR_USER_ID_NOT_FOUND.getError());
        }
        return id ;
    }



}
