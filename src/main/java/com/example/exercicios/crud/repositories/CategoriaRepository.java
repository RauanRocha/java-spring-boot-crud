package com.example.exercicios.crud.repositories;

import com.example.exercicios.crud.models.CategoriaModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<CategoriaModel, Long> {
}
