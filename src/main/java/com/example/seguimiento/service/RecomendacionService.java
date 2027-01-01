package com.example.seguimiento.service;

import com.example.seguimiento.exception.ApiException;
import com.example.seguimiento.exception.Errors;
import com.example.seguimiento.model.*;
import com.example.seguimiento.repository.RecomendacionRepository;
import org.springframework.stereotype.Service;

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
    public Recomendacion createRecomendacion(Recomendacion recomendacion){
        validateRecomendation(recomendacion);
        validateObjetivo(recomendacion.getObjetivo());
        recomendacion.setIdRecomendacion(0);
        recomendacion.setEjercicio(validateEjercicio(recomendacion.getEjercicio()));
        recomendacion.setAlimentacion(validateAlimentacion(recomendacion.getAlimentacion()));
        return recomendacionRepository.save(recomendacion);

    }

    private List<Alimentacion> validateAlimentacion(List<Alimentacion>alimentacion) {
        if (alimentacion== null){
            throw new ApiException(Errors.ERRORS_PARAMETER_NOT_VALID);
        }
        for (Alimentacion e: alimentacion){
            if (e== null || e.getNombreAlimento()== null||e.getNombreAlimento().isBlank()|| e.getCalorias()<0){
                throw new ApiException(Errors.ERRORS_PARAMETER_NOT_VALID);
            }
        }
        return alimentacion;

    }

    private List<Ejercicio> validateEjercicio(List<Ejercicio>list) {
        if (list== null || list.isEmpty()){
            throw new ApiException(Errors.ERRORS_PARAMETER_NOT_VALID);
        }
        for (Ejercicio e: list){
            if(e==null||e.getNombre()==null||e.getNombre().isBlank()){
                throw new ApiException(Errors.ERRORS_PARAMETER_NOT_VALID);

            }

        }
        return  list;
    }

    private void validateRecomendation(Recomendacion recomendacion) {
        if (recomendacion == null){
            throw  new ApiException(Errors.ERRORS_PARAMETER_NOT_VALID);
        }
        if (recomendacion.getNombre()==null|| recomendacion.getNombre().isBlank()){
            throw new ApiException(Errors.ERRORS_PARAMETER_NOT_VALID);
        }

    }



}
