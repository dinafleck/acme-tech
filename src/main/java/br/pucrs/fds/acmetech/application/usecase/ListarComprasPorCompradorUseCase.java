package br.pucrs.fds.acmetech.application.usecase;
import br.pucrs.fds.acmetech.domain.model.Venda;
import br.pucrs.fds.acmetech.domain.repository.VendaRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ListarComprasPorCompradorUseCase {

    private final VendaRepository vendaRepository;

    public ListarComprasPorCompradorUseCase(VendaRepository vendaRepository) {
        this.vendaRepository = vendaRepository;
    }

    public List<Venda> executar(Long codComprador) {
        return vendaRepository.findByComprador(codComprador);
    }
}
