package br.pucrs.fds.acmetech.application.usecase;
import br.pucrs.fds.acmetech.domain.model.Comprador;
import br.pucrs.fds.acmetech.domain.repository.CompradorRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ListarCompradoresUseCase {

    private final CompradorRepository compradorRepository;

    public ListarCompradoresUseCase(CompradorRepository compradorRepository) {
        this.compradorRepository = compradorRepository;
    }

    public List<Comprador> executar() {
        return compradorRepository.findAll();
    }
}

