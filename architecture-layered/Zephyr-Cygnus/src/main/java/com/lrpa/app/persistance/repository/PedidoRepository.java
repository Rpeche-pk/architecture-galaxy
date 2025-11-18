package com.lrpa.app.persistance.repository;

import com.lrpa.app.persistance.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}