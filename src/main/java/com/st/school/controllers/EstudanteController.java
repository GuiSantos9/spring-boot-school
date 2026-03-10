package com.st.school.controllers;

import com.st.school.models.EstudanteModel;
import com.st.school.services.EstudanteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.net.URL;
import java.util.List;
import java.util.Optional;

//receberemos urls nessa classe
//refere-se a classe de controladores
@RestController
@RequestMapping("/estudantes")
public class EstudanteController {

    @Autowired
    private EstudanteService estudanteService;

    //lista os dados
    @GetMapping
    public ResponseEntity<List<EstudanteModel>> findAll(){
       List<EstudanteModel> list = estudanteService.findAll();
        return ResponseEntity.ok().body(list);
    }

    //cria dados
    @PostMapping
    public ResponseEntity<EstudanteModel> criarEstudante(@RequestBody EstudanteModel estudanteModel){
        EstudanteModel requeste = estudanteService.criarEstudante(estudanteModel);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequestUri()
                .path("/{id}").
                buildAndExpand(requeste.getId()).toUri();
        return ResponseEntity.created(uri).body(requeste);
    }

    //deleta os dados
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletarEstudante(@PathVariable Long id){
        estudanteService.deletarEstudante(id);
        return ResponseEntity.noContent().build();
    }

    //busca os dados
    @GetMapping("/{id}")
    public EstudanteModel buscarPorid(@PathVariable Long id){
        return estudanteService.buscarEstudante(id);
    }

    //atualiza os dados
    @PutMapping("/{id}")
    public ResponseEntity<EstudanteModel> atualizarPorId(@PathVariable Long id, @RequestBody EstudanteModel estudanteModel){
        EstudanteModel put = estudanteService.atualizarEstudante(id, estudanteModel);

        return ResponseEntity.status(200).body(put);
    }


}
