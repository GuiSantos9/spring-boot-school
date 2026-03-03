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

    //cria dados
    @PostMapping
    public EstudanteModel friar(@RequestBody EstudanteModel estudanteModel){
        return estudanteService.criarEstudante(estudanteModel);
    }

    //deleta os dados
    @DeleteMapping("/{id}")
    public void deletarEstudante(@PathVariable Long id){
        estudanteService.deletarEstudante(id);
    }

    //busca os dados
    @GetMapping("/{id}")
    public EstudanteModel buscarPorid(@PathVariable Long id){
        return estudanteService.buscarEstudante(id);
    }

    //atualiza os dados
    @PutMapping("/{id}")
    public EstudanteModel atualizarPorId(@PathVariable Long id, @RequestBody EstudanteModel estudanteModel){
        return estudanteService.atualizarEstudante(id, estudanteModel);
    }

}
