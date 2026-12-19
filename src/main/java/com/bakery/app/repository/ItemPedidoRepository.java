package com.bakery.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bakery.app.model.ItemPedido;

public interface ItemPedidoRepository extends JpaRepository<ItemPedido , Long> {

    
} 