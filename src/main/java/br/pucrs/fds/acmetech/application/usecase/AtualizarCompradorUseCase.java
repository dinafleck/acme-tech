package br.pucrs.fds.acmetech.application.usecase;
import br.pucrs.fds.acmetech.domain.model.Comprador;
import br.pucrs.fds.acmetech.domain.repository.CompradorRepository;
import org.springframework.stereotype.Service;
@Service
public class AtualizarCompradorUseCase {

    private final CompradorRepository compradorRepository;

    public AtualizarCompradorUseCase(CompradorRepository compradorRepository) {
        this.compradorRepository = compradorRepository;
    }

    public boolean executar(Long cod, Comprador dadosAtualizados) {

        Comprador existente = compradorRepository.findById(cod)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Comprador não encontrado: " + cod));

        existente.setNome(dadosAtualizados.getNome());
        existente.setPais(dadosAtualizados.getPais());
        existente.setEmail(dadosAtualizados.getEmail());

        return compradorRepository.save(existente);
    }
}

