package com.example.exercicios.crud.repositories;

import com.example.exercicios.crud.models.TarefaModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<TarefaModel, Long> {
}