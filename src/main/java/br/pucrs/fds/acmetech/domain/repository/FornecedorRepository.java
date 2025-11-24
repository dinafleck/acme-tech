package br.pucrs.fds.acmetech.domain.repository;

import br.pucrs.fds.acmetech.domain.model.Fornecedor;
import java.util.List;
import java.util.Optional;

public interface FornecedorRepository {

    Optional<Fornecedor> findById(Long id);

    List<Fornecedor> findAll();

    boolean save(Fornecedor fornecedor);

    boolean existsById(Long id);
}
