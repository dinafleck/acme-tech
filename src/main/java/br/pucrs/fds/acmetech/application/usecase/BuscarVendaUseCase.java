package br.pucrs.fds.acmetech.application.usecase;
import br.pucrs.fds.acmetech.domain.model.Venda;
import br.pucrs.fds.acmetech.domain.repository.VendaRepository;
import org.springframework.stereotype.Service;

@Service
public class BuscarVendaUseCase {

    private final VendaRepository vendaRepository;

    public BuscarVendaUseCase(VendaRepository vendaRepository) {
        this.vendaRepository = vendaRepository;
    }

    public Venda executar(Long num) {
        return vendaRepository.findByNum(num)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Venda não encontrada: " + num));
    }
}
