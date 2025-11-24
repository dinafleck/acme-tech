package br.pucrs.fds.acmetech.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tecnologia")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TecnologiaEntity {

    @Id
    private Long id;

    private String modelo;

    private String descricao;

    private double valorBase;

    // armazenado em kg
    private double peso;

    // armazenado em °C
    private double temperatura;

    @ManyToOne
    @JoinColumn(name = "fornecedor_cod")
    private FornecedorEntity fornecedor;
}
