package br.pucrs.fds.acmetech.client;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;

public class VendaClientModel {

    private Long num;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private LocalDate data;

    private double valorFinal;
    private Long codComprador;
    private Long tecnologiaId;
    private boolean removida;

    public Long getNum() { return num; }
    public void setNum(Long num) { this.num = num; }

    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }

    public double getValorFinal() { return valorFinal; }
    public void setValorFinal(double valorFinal) { this.valorFinal = valorFinal; }

    public Long getCodComprador() { return codComprador; }
    public void setCodComprador(Long codComprador) { this.codComprador = codComprador; }

    public Long getTecnologiaId() { return tecnologiaId; }
    public void setTecnologiaId(Long tecnologiaId) { this.tecnologiaId = tecnologiaId; }

    public boolean isRemovida() { return removida; }
    public void setRemovida(boolean removida) { this.removida = removida; }

    @Override
    public String toString() {
        return "VendaClientModel{" + "num=" + num + ", data=" + data + ", valorFinal=" + valorFinal + ", codComprador=" + codComprador + ", tecnologiaId=" + tecnologiaId + ", removida=" + removida + '}';
    }
}
