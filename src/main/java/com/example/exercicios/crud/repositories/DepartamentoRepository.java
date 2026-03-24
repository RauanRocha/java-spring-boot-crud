package com.example.exercicios.crud.repositories;

import com.example.exercicios.crud.models.DepartamentoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartamentoRepository extends JpaRepository<DepartamentoModel, Long> {}