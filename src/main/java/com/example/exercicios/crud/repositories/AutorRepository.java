package com.example.exercicios.crud.repositories;

import com.example.exercicios.crud.models.AutorModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepository extends JpaRepository<AutorModel, Long> {
}