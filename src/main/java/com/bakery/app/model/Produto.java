package com.bakery.app.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter 
@NoArgsConstructor
@AllArgsConstructor

public class Produto {
    private Long id ;
    private String nome ;
    private Integer estoque ;
    private Double preco ;

}
