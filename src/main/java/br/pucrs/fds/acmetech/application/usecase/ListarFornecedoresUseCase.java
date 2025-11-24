package br.pucrs.fds.acmetech.application.usecase;

import br.pucrs.fds.acmetech.domain.model.Fornecedor;
import br.pucrs.fds.acmetech.domain.repository.FornecedorRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ListarFornecedoresUseCase {

    private final FornecedorRepository fornecedorRepository;

    public ListarFornecedoresUseCase(FornecedorRepository fornecedorRepository) {
        this.fornecedorRepository = fornecedorRepository;
    }

    public List<Fornecedor> executar() {
        return fornecedorRepository.findAll();
    }
}
