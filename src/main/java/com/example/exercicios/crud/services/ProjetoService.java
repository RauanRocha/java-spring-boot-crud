package com.example.exercicios.crud.services;

import com.example.exercicios.crud.models.ProjetoModel;
import com.example.exercicios.crud.repositories.ProjetoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjetoService {

    @Autowired
    private ProjetoRepository repository;

    public List<ProjetoModel> findAll() {
        return repository.findAll();
    }

    public ProjetoModel create(ProjetoModel projeto) {
        return repository.save(projeto);
    }

    public Optional<ProjetoModel> findById(Long id) {
        return repository.findById(id);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}