package br.pucrs.fds.acmetech.infrastructure.persistence.entity;

import br.pucrs.fds.acmetech.domain.enums.Area;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "fornecedor")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FornecedorEntity {

    @Id
    private Long cod;

    private String nome;

    private LocalDate dataFundacao;

    @Enumerated(EnumType.STRING)
    private Area area;

    @OneToMany(mappedBy = "fornecedor")
    private List<TecnologiaEntity> tecnologias;
}
