package com.example.exercicios.crud.services;

import com.example.exercicios.crud.models.DepartamentoModel;
import com.example.exercicios.crud.repositories.DepartamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartamentoService {

    @Autowired
    private DepartamentoRepository repository;

    public List<DepartamentoModel> findAll() { return repository.findAll(); }
    public DepartamentoModel create(DepartamentoModel d) { return repository.save(d); }
    public Optional<DepartamentoModel> findById(Long id) { return repository.findById(id); }
    public void delete(Long id) { repository.deleteById(id); }
}