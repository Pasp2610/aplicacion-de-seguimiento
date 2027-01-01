package com.example.seguimiento.service;

import com.example.seguimiento.exception.ApiException;
import com.example.seguimiento.exception.Errors;
import com.example.seguimiento.model.Objetivo;
import com.example.seguimiento.model.Recomendacion;
import com.example.seguimiento.model.Usuario;
import com.example.seguimiento.repository.RecomendacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class RecomendacionService   {

    private final UsuarioService usuarioService;
    private final RecomendacionRepository recomendacionRepository;

    public RecomendacionService(UsuarioService usuarioService, RecomendacionRepository recomendacionRepository) {
        this.usuarioService = usuarioService;
        this.recomendacionRepository = recomendacionRepository;
    }


    public List<Recomendacion> findRecomendationByIdUser(int id) {
       Usuario find=  usuarioService.getUserById(id);
       return recomendacionRepository.findByObjetivo(validateObjetivo(find.getObjetivo()));

    }

    private Objetivo validateObjetivo(Objetivo objetivo) {

        if (objetivo==null){
            throw new ApiException(Errors.ERRORS_PARAMETER_NOT_VALID);
        }
        return objetivo;
    }

}
