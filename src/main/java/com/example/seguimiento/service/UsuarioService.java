package com.example.seguimiento.service;

import com.example.seguimiento.exception.ApiException;
import com.example.seguimiento.exception.Errors;
import com.example.seguimiento.model.Usuario;
import org.springframework.stereotype.Service;


@Service
public class UsuarioService {
    private final  UsuarioRepository usuarioRepository;
    private ApiException apiException;

    private Usuario usuario;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }
    public Usuario getUserById(int id){
        int validate= validateIdUser(id);
        return usuarioRepository.findById(validate)
                .orElseThrow(() -> new ApiException(Errors.ERROR_USER_ID_NOT_FOUND));}


    private int validateIdUser(int id) {
        if (id<= 0 ){
            throw  new ApiException(Errors.ERRORS_ID_NOT_VALID);

        }
        return id ;
    }



}
