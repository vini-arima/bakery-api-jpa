package com.bakery.app.model;

import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter 
@NoArgsConstructor
@AllArgsConstructor

public class ItemPedido {
    private Long id ;
    private String nome ;
    private Double preco_unitario ;
    private Integer quantidade ;
    private Double subtotal ;

    private Pedido pedido;
}
