package com.example.seguimiento.controller;

import com.example.seguimiento.model.Recomendacion;
import com.example.seguimiento.service.RecomendacionService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recomendaciones")
public class RecomendacionController {
    private  final RecomendacionService recomendacionService;

    public RecomendacionController(RecomendacionService recomendacionService) {
        this.recomendacionService = recomendacionService;
    }

    @GetMapping("usuario/{id}")
    public List<Recomendacion> getRecomendationByidUser(@PathVariable int id){
        return recomendacionService.findRecomendationByIdUser(id);
    }
    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public Recomendacion createRecomendacion(@RequestBody Recomendacion recomendacion){
        return recomendacionService.createRecomendacion(recomendacion);

    }

}
