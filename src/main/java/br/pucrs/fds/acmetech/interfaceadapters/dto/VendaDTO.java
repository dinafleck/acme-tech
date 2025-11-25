package br.pucrs.fds.acmetech.interfaceadapters.dto;


import lombok.Getter;
import lombok.Setter;


import java.time.LocalDate;


@Getter
@Setter
public class VendaDTO {


private Long num;
private LocalDate data;
private double valorFinal;


private Long codComprador;
private Long tecnologiaId;


private boolean removida;

public Long getCodTecnologia() {
return tecnologiaId;
}
}