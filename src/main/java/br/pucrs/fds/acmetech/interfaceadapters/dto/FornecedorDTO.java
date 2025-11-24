package br.pucrs.fds.acmetech.interfaceadapters.dto;

import br.pucrs.fds.acmetech.domain.enums.Area;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class FornecedorDTO {

    private Long cod;
    private String nome;
    private LocalDate dataFundacao;
    private Area area;
}
