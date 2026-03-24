package com.example.exercicios.crud.services;

import com.example.exercicios.crud.models.TarefaModel;
import com.example.exercicios.crud.repositories.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TarefaService {

    @Autowired
    private TarefaRepository repository;

    public List<TarefaModel> findAll() {
        return repository.findAll();
    }

    public TarefaModel create(TarefaModel tarefa) {
        return repository.save(tarefa);
    }

    public Optional<TarefaModel> findById(Long id) {
        return repository.findById(id);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}