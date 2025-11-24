package br.pucrs.fds.acmetech.domain.model;

import br.pucrs.fds.acmetech.domain.enums.Area;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class Fornecedor extends Participante {

    private LocalDate dataFundacao;
    private Area area;

    public Fornecedor(Long cod, String nome, LocalDate dataFundacao, Area area) {
        super(cod, nome);
        this.dataFundacao = dataFundacao;
        this.area = area;
    }
}
