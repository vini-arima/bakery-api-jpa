package com.bakery.app.model;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter 
@NoArgsConstructor
@AllArgsConstructor

public class Pedido {
    private Long id ; 
    private LocalDate data_hora ;
    private Double valor_total ; 

    private ItemPedido itemPedido ;
}
