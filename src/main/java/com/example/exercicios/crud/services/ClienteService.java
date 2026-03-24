package com.example.exercicios.crud.services;

import com.example.exercicios.crud.models.ClienteModel;
import com.example.exercicios.crud.repositories.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository repository;

    public List<ClienteModel> findAll() {
        return repository.findAll();
    }

    public ClienteModel create(ClienteModel cliente) {
        return repository.save(cliente);
    }

    public Optional<ClienteModel> findById(Long id) {
        return repository.findById(id);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}