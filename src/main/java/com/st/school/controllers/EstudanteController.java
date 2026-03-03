package com.st.school.controllers;

import com.st.school.models.EstudanteModel;
import com.st.school.services.EstudanteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//receberemos urls nessa classe
//refere-se a classe de controladores
@RestController
@RequestMapping("/estudantes")
public class EstudanteController {

    @Autowired
    private EstudanteService estudanteService;

    //lista os dados
    @GetMapping
    public List<EstudanteModel> findAll(){
        return estudanteService.findAll();
    }

    @PostMapping
    public EstudanteModel criarEstudante(@RequestBody EstudanteModel estudanteModel){
        return estudanteService.criarEstudante(estudanteModel);
    }

    @DeleteMapping("/{id}")
    public void deletarEstudante(@PathVariable Long id){
        estudanteService.deletarEstudante(id);
    }

}
