package com.example.exercicios.crud.repositories;

import com.example.exercicios.crud.models.ProjetoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjetoRepository extends JpaRepository<ProjetoModel, Long> {
}