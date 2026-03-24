package com.example.exercicios.crud.repositories;

import com.example.exercicios.crud.models.ProdutoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<ProdutoModel, Long> {
}

