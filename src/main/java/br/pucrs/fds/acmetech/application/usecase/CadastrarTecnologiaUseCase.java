package br.pucrs.fds.acmetech.application.usecase;

import br.pucrs.fds.acmetech.domain.model.Fornecedor;
import br.pucrs.fds.acmetech.domain.model.Tecnologia;
import br.pucrs.fds.acmetech.domain.repository.FornecedorRepository;
import br.pucrs.fds.acmetech.domain.repository.TecnologiaRepository;
import org.springframework.stereotype.Service;

@Service
public class CadastrarTecnologiaUseCase {

    private final TecnologiaRepository tecnologiaRepository;
    private final FornecedorRepository fornecedorRepository;

    public CadastrarTecnologiaUseCase(TecnologiaRepository tecnologiaRepository, FornecedorRepository fornecedorRepository) {
        this.tecnologiaRepository = tecnologiaRepository;
        this.fornecedorRepository = fornecedorRepository;
    }

    public boolean executar(Tecnologia tecnologia, Long codFornecedor) {

        Fornecedor fornecedor = fornecedorRepository.findById(codFornecedor)
                .orElseThrow(() -> new IllegalArgumentException("Fornecedor não encontrado: " + codFornecedor));

        tecnologia.setFornecedor(fornecedor);

        if (tecnologiaRepository.existsById(tecnologia.getId())) {
            throw new IllegalArgumentException("Já existe tecnologia com id " + tecnologia.getId());
        }

        return tecnologiaRepository.save(tecnologia);
    }
}
