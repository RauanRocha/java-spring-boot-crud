package com.example.exercicios.crud.services;

import com.example.exercicios.crud.models.FornecedorModel;
import com.example.exercicios.crud.repositories.FornecedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FornecedorService {

    @Autowired
    private FornecedorRepository repository;

    public List<FornecedorModel> findAll() {
        return repository.findAll();
    }

    public FornecedorModel create(FornecedorModel fornecedor) {
        return repository.save(fornecedor);
    }

    public Optional<FornecedorModel> findById(Long id) {
        return repository.findById(id);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}