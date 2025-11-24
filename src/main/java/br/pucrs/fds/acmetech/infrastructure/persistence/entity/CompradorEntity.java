package br.pucrs.fds.acmetech.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "comprador")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompradorEntity {

    @Id
    private Long cod;

    private String nome;

    private String pais;

    private String email;

    @OneToMany(mappedBy = "comprador")
    private List<VendaEntity> vendas;
}
