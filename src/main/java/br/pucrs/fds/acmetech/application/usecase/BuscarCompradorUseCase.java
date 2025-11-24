package br.pucrs.fds.acmetech.application.usecase;
import br.pucrs.fds.acmetech.domain.model.Comprador;
import br.pucrs.fds.acmetech.domain.repository.CompradorRepository;
import org.springframework.stereotype.Service;
@Service
public class BuscarCompradorUseCase {

    private final CompradorRepository compradorRepository;

    public BuscarCompradorUseCase(CompradorRepository compradorRepository) {
        this.compradorRepository = compradorRepository;
    }

    public Comprador executar(Long cod) {
        return compradorRepository.findById(cod)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Comprador não encontrado: " + cod));
    }
}
