package br.pucrs.fds.acmetech.application.usecase;
import br.pucrs.fds.acmetech.domain.model.Fornecedor;
import br.pucrs.fds.acmetech.domain.repository.FornecedorRepository;
import org.springframework.stereotype.Service;

@Service
public class BuscarFornecedorUseCase {

    private final FornecedorRepository fornecedorRepository;

    public BuscarFornecedorUseCase(FornecedorRepository fornecedorRepository) {
        this.fornecedorRepository = fornecedorRepository;
    }

    public Fornecedor executar(Long cod) {
        return fornecedorRepository.findById(cod)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Fornecedor não encontrado: " + cod));
    }
}
