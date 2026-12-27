package com.example.seguimiento.controller;

import com.example.seguimiento.model.Errors;
import com.example.seguimiento.model.Usuario;

import com.example.seguimiento.service.UsuarioService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }


    @GetMapping ("/{id}")
    public Usuario obtenerUsuario(@PathVariable int id){
        if (id<=0){
            throw new IllegalArgumentException(Errors.ERROR_USER_ID_NOT_FOUND.getError());
        }
        return usuarioService.getUserById(id);

    }


}
