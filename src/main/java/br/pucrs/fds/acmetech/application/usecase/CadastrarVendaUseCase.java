package br.pucrs.fds.acmetech.application.usecase;

import br.pucrs.fds.acmetech.domain.model.Comprador;
import br.pucrs.fds.acmetech.domain.model.Tecnologia;
import br.pucrs.fds.acmetech.domain.model.Venda;
import br.pucrs.fds.acmetech.domain.repository.CompradorRepository;
import br.pucrs.fds.acmetech.domain.repository.TecnologiaRepository;
import br.pucrs.fds.acmetech.domain.repository.VendaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class CadastrarVendaUseCase {

    private final CompradorRepository compradorRepository;
    private final TecnologiaRepository tecnologiaRepository;
    private final VendaRepository vendaRepository;
    private final CalcularValorFinalVendaUseCase calcularValorFinalVendaUseCase;

    public CadastrarVendaUseCase(CompradorRepository compradorRepository,
                                TecnologiaRepository tecnologiaRepository,
                                VendaRepository vendaRepository,
                                CalcularValorFinalVendaUseCase calcularValorFinalVendaUseCase) {
        this.compradorRepository = compradorRepository;
        this.tecnologiaRepository = tecnologiaRepository;
        this.vendaRepository = vendaRepository;
        this.calcularValorFinalVendaUseCase = calcularValorFinalVendaUseCase;
    }

    public boolean executar(Long numVenda,
                            Long codComprador,
                            Long tecnologiaId,
                            LocalDate dataVenda) {

        Comprador comprador = compradorRepository.findById(codComprador)
                .orElseThrow(() -> new IllegalArgumentException("Comprador não encontrado: " + codComprador));

        Tecnologia tecnologia = tecnologiaRepository.findById(tecnologiaId)
                .orElseThrow(() -> new IllegalArgumentException("Tecnologia não encontrada: " + tecnologiaId));

        double valorFinal = calcularValorFinalVendaUseCase.calcular(tecnologiaId, codComprador);

        Venda venda = new Venda();
        venda.setNum(numVenda);
        venda.setData(dataVenda != null ? dataVenda : LocalDate.now());
        venda.setComprador(comprador);
        venda.setTecnologia(tecnologia);
        venda.setValorFinal(valorFinal);
        venda.setRemovida(false);

        return vendaRepository.save(venda);
    }
}
