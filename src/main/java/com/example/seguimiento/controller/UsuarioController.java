package com.example.seguimiento.controller;
import com.example.seguimiento.model.Usuario;
import com.example.seguimiento.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }


    @GetMapping ("/{id}")
    public Usuario obtenerUsuario(@PathVariable int id){
        return usuarioService.getUserById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Usuario crearUsuario(@RequestBody Usuario usuario){
        return usuarioService.createUser(usuario);

    }
    @GetMapping
    public List<Usuario>obtenerTodosLosUsuarios(){
        return usuarioService.listAllUser();

    }
    @PutMapping ("/{id}")
    public Usuario actualizarUsuario(@RequestBody Usuario usuario ,@PathVariable int id ){
        return usuarioService.updateUser(id,usuario);

    }
    @GetMapping("/peso-mayor")
    public  List<Usuario>obtenerPesoMayor(@RequestParam double peso){
        return usuarioService.findByWeightGreater(peso);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public  void eliminarUsuarioPorId(@PathVariable int id){
        usuarioService.deleteUser(id);
    }



}
