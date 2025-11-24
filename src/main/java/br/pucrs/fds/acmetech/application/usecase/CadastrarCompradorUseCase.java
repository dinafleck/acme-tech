package br.pucrs.fds.acmetech.application.usecase;
import br.pucrs.fds.acmetech.domain.model.Comprador;
import br.pucrs.fds.acmetech.domain.repository.CompradorRepository;
import org.springframework.stereotype.Service;

@Service
public class CadastrarCompradorUseCase {

    private final CompradorRepository compradorRepository;

    public CadastrarCompradorUseCase(CompradorRepository compradorRepository) {
        this.compradorRepository = compradorRepository;
    }

    public boolean executar(Comprador comprador) {

        if (compradorRepository.existsById(comprador.getCod())) {
            throw new IllegalArgumentException(
                    "Já existe comprador com código " + comprador.getCod());
        }

        return compradorRepository.save(comprador);
    }
}
