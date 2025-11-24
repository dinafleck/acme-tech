package br.pucrs.fds.acmetech.infrastructure.persistence.adapter;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import br.pucrs.fds.acmetech.domain.model.Comprador;
import br.pucrs.fds.acmetech.domain.repository.CompradorRepository;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.CompradorEntity;
import br.pucrs.fds.acmetech.infrastructure.persistence.repository.CompradorJpaRepository;
import br.pucrs.fds.acmetech.interfaceadapters.mapper.CompradorMapper;

@Component
public class CompradorRepositoryImpl implements CompradorRepository {

    private final CompradorJpaRepository jpa;

    public CompradorRepositoryImpl(CompradorJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Optional<Comprador> findById(Long id) {
        return jpa.findById(id).map(CompradorMapper::toDomain);
    }

    @Override
    public List<Comprador> findAll() {
        return jpa.findAll().stream()
                .map(CompradorMapper::toDomain)
                .toList();
    }

    @Override
    public boolean save(Comprador comprador) {
        CompradorEntity entity = CompradorMapper.toEntity(comprador);
        jpa.save(entity);
        return true;
    }

    @Override
    public boolean existsById(Long id) {
        return jpa.existsById(id);
    }
}
