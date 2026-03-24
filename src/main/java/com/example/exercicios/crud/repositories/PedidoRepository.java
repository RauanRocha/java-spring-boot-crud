package com.example.exercicios.crud.repositories;

import com.example.exercicios.crud.models.PedidoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<PedidoModel, Long> {
}

