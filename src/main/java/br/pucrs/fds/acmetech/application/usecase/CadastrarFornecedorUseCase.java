package br.pucrs.fds.acmetech.application.usecase;

import br.pucrs.fds.acmetech.domain.model.Fornecedor;
import br.pucrs.fds.acmetech.domain.repository.FornecedorRepository;
import org.springframework.stereotype.Service;

@Service
public class CadastrarFornecedorUseCase {

    private final FornecedorRepository fornecedorRepository;

    public CadastrarFornecedorUseCase(FornecedorRepository fornecedorRepository) {
        this.fornecedorRepository = fornecedorRepository;
    }

    public boolean executar(Fornecedor fornecedor) {

        if (fornecedorRepository.existsById(fornecedor.getCod())) {
            throw new IllegalArgumentException(
                    "Já existe fornecedor com código " + fornecedor.getCod());
        }

        return fornecedorRepository.save(fornecedor);
    }
}
