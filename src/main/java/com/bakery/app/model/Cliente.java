package com.bakery.app.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter 
@NoArgsConstructor
@AllArgsConstructor

public class Cliente {
    private Long id ;
    private String nome ;
    private Double preco_unitario ;
    private Integer quantidade ;
}
