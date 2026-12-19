package com.bakery.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bakery.app.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto , Long>{
    
}
