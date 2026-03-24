package com.example.exercicios.crud.repositories;

import com.example.exercicios.crud.models.FornecedorModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FornecedorRepository extends JpaRepository<FornecedorModel, Long> {
}