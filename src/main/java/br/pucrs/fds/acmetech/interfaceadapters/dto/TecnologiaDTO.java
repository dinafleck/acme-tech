package br.pucrs.fds.acmetech.interfaceadapters.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TecnologiaDTO {

    private Long id;
    private String modelo;
    private String descricao;
    private double valorBase;
    private double peso;
    private double temperatura;

    private Long codFornecedor;
}
