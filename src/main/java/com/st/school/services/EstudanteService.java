package com.st.school.services;

import com.st.school.models.EstudanteModel;
import com.st.school.repositories.EstudanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudanteService {

    //injeção de dependencias somente dentro da classe
    //
    @Autowired
    private EstudanteRepository estudanteRepository;

    //metodo para listar estudantes
    public List<EstudanteModel> findAll(){
        return estudanteRepository.findAll();
    }

    //metodo para criar estudantes
    public EstudanteModel criarEstudante(EstudanteModel estudanteModel){
        return estudanteRepository.save(estudanteModel);
    }

    //metodo para deletar estudante
    public void deletarEstudante(Long id){
        estudanteRepository.deleteById(id);
    }

}
