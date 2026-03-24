package com.example.exercicios.crud.repositories;

import com.example.exercicios.crud.models.LivroModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<LivroModel, Long> {
}
