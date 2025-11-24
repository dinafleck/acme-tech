package br.pucrs.fds.acmetech.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Tecnologia {

    private Long id;
    private String modelo;
    private String descricao;
    private double valorBase;
    private double peso;         
    private double temperatura;  
    private Fornecedor fornecedor;
}
