package com.bakery.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bakery.app.model.Cliente;

public interface ClienteRepository extends JpaRepository< Cliente , Long > {
    
}
