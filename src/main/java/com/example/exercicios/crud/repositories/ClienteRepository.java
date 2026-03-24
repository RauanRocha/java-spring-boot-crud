package com.example.exercicios.crud.repositories;

import com.example.exercicios.crud.models.ClienteModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<ClienteModel, Long> {
}
