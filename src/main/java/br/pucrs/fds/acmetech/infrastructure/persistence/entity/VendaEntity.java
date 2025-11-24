package br.pucrs.fds.acmetech.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "venda")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VendaEntity {

    @Id
    private Long num;

    private LocalDate data;

    private double valorFinal;

    private boolean removida;

    @ManyToOne
    @JoinColumn(name = "comprador_cod")
    private CompradorEntity comprador;

    @ManyToOne
    @JoinColumn(name = "tecnologia_id")
    private TecnologiaEntity tecnologia;
}
