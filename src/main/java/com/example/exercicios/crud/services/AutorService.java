package com.example.exercicios.crud.services;

import com.example.exercicios.crud.models.AutorModel;
import com.example.exercicios.crud.repositories.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AutorService {
    @Autowired
    private AutorRepository autorRepository;

    public List<AutorModel> findAll() {
        return autorRepository.findAll();
    }

    public Optional<AutorModel> buscarPorId(Long id) {
        return autorRepository.findById(id);
    }

    public AutorModel criarAutor(AutorModel autor) {
        return autorRepository.save(autor);
    }

    public void deletar(Long id) {
        autorRepository.deleteById(id);
    }
}