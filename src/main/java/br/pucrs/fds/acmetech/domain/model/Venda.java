package br.pucrs.fds.acmetech.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Venda {

    private Long num;
    private LocalDate data;
    private double valorFinal;

    private Comprador comprador;
    private Tecnologia tecnologia;

    private boolean removida;
}
