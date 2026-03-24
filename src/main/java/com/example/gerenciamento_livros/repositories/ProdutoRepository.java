package com.example.gerenciamento_livros.repositories;

import com.example.gerenciamento_livros.models.ProdutoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<ProdutoModel, Long> {
}

