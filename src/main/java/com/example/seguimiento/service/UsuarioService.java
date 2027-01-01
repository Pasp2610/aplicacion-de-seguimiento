package com.example.seguimiento.service;

import com.example.seguimiento.exception.ApiException;
import com.example.seguimiento.exception.Errors;
import com.example.seguimiento.model.Usuario;
import com.example.seguimiento.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;



    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario getUserById(int id) {
        int validate = validateIdUser(id);
        return usuarioRepository.findById(validate)
                .orElseThrow(() -> new ApiException(Errors.ERROR_USER_ID_NOT_FOUND));
    }


    private int validateIdUser(int id) {
        if (id <= 0) {
            throw new ApiException(Errors.ERRORS_ID_NOT_VALID);

        }
        return id;
    }

    public Usuario createUser(Usuario usuario) {
        validateUser(usuario);
        usuario.setIdUsuario(0);


        return usuarioRepository.save(usuario);
    }

    private void validateUser(Usuario usuario) {
        if (usuario == null) {
            throw new ApiException(Errors.ERRORS_USER_DOESNT_EXIST);
        }
        if (usuario.getAltura() <= 0 || usuario.getPeso() <= 0) {
            throw new ApiException(Errors.USER_HEIGHT_OR_WEIGHT_INVALID);
        }
        if (usuario.getObjetivo()== null){
            throw  new ApiException(Errors.ERRORS_PARAMETER_NOT_VALID);
        }
    }

    public List<Usuario> listAllUser() {
        return usuarioRepository.findAll();
    }

    public Usuario updateUser(int id, Usuario usuario) {
        validateUser(usuario);
        Usuario user = getUserById(id);
        user.setAltura(usuario.getAltura());
        user.setPeso(usuario.getPeso());
        user.setObjetivo(usuario.getObjetivo());
        user.setFechaInicio(usuario.getFechaInicio());
        return usuarioRepository.save(user);
    }

    public List<Usuario> findByWeightGreater(Double peso) {
        if (peso <= 0) {
            throw new ApiException(Errors.USER_HEIGHT_OR_WEIGHT_INVALID);
        }
        return usuarioRepository.buscarPorPeso(peso);
    }

    public void deleteUser(int id) {
    getUserById(id);
    usuarioRepository.deleteById(id);
    }

}


