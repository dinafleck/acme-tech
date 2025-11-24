package br.pucrs.fds.acmetech.infrastructure.persistence.adapter;

import br.pucrs.fds.acmetech.domain.model.Fornecedor;
import br.pucrs.fds.acmetech.domain.repository.FornecedorRepository;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.FornecedorEntity;
import br.pucrs.fds.acmetech.infrastructure.persistence.repository.FornecedorJpaRepository;
import br.pucrs.fds.acmetech.interfaceadapters.mapper.FornecedorMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class FornecedorRepositoryImpl implements FornecedorRepository {

    private final FornecedorJpaRepository jpa;

    public FornecedorRepositoryImpl(FornecedorJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Optional<Fornecedor> findById(Long id) {
        return jpa.findById(id).map(FornecedorMapper::toDomain);
    }

    @Override
    public List<Fornecedor> findAll() {
        return jpa.findAll().stream()
                .map(FornecedorMapper::toDomain)
                .toList();
    }

    @Override
    public boolean save(Fornecedor fornecedor) {
        FornecedorEntity entity = FornecedorMapper.toEntity(fornecedor);
        jpa.save(entity);
        return true;
    }

    @Override
    public boolean existsById(Long id) {
        return jpa.existsById(id);
    }
}
