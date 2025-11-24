package br.pucrs.fds.acmetech.application.usecase;
import br.pucrs.fds.acmetech.domain.model.Venda;
import br.pucrs.fds.acmetech.domain.repository.VendaRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ListarVendasUseCase {

    private final VendaRepository vendaRepository;

    public ListarVendasUseCase(VendaRepository vendaRepository) {
        this.vendaRepository = vendaRepository;
    }

    public List<Venda> executar() {
        return vendaRepository.findAll().stream()
        .filter(v -> !v.isRemovida())
        .toList();
    }
}

