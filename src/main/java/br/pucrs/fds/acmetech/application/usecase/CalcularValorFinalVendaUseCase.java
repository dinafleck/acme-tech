package br.pucrs.fds.acmetech.application.usecase;

import br.pucrs.fds.acmetech.domain.enums.Area;
import br.pucrs.fds.acmetech.domain.model.Tecnologia;
import br.pucrs.fds.acmetech.domain.model.Venda;
import br.pucrs.fds.acmetech.domain.repository.TecnologiaRepository;
import br.pucrs.fds.acmetech.domain.repository.VendaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CalcularValorFinalVendaUseCase {

    private final TecnologiaRepository tecnologiaRepository;
    private final VendaRepository vendaRepository;

    public CalcularValorFinalVendaUseCase(TecnologiaRepository tecnologiaRepository, VendaRepository vendaRepository) {
        this.tecnologiaRepository = tecnologiaRepository;
        this.vendaRepository = vendaRepository;
    }

    public double calcular(Long tecnologiaId, Long codComprador) {

        Tecnologia tecnologia = tecnologiaRepository.findById(tecnologiaId)
                .orElseThrow(() -> new IllegalArgumentException("Tecnologia não encontrada: " + tecnologiaId));

        double valorBase = tecnologia.getValorBase();

        // 1) Acréscimo por área do fornecedor
        Area area = tecnologia.getFornecedor().getArea();
        double fatorArea = switch (area) {
            case TI -> 1.20;
            case ANDROIDES -> 1.15;
            case EMERGENTE -> 1.25;
            case ALIMENTOS -> 1.10;
        };

        double valorComAcrescimo = valorBase * fatorArea;

        // 2) Desconto por compras anteriores (1% por compra, máx 10%)
        List<Venda> vendasComprador = vendaRepository.findByComprador(codComprador);

        long qtdVendasValidas = vendasComprador.stream()
                .filter(v -> !v.isRemovida())
                .count();

        double percentualDesconto = Math.min(qtdVendasValidas, 10) * 0.01; 
        double valorFinal = valorComAcrescimo * (1 - percentualDesconto);

        return valorFinal;
    }
}
