package br.pucrs.fds.acmetech.infrastructure.persistence.adapter;

import br.pucrs.fds.acmetech.domain.model.Tecnologia;
import br.pucrs.fds.acmetech.domain.repository.TecnologiaRepository;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.TecnologiaEntity;
import br.pucrs.fds.acmetech.infrastructure.persistence.repository.TecnologiaJpaRepository;
import br.pucrs.fds.acmetech.interfaceadapters.mapper.TecnologiaMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class TecnologiaRepositoryImpl implements TecnologiaRepository {

    private final TecnologiaJpaRepository jpa;

    public TecnologiaRepositoryImpl(TecnologiaJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Optional<Tecnologia> findById(Long id) {
        return jpa.findById(id)
                .map(TecnologiaMapper::toDomain);
    }

    @Override
    public List<Tecnologia> findAll() {
        return jpa.findAll().stream()
                .map(TecnologiaMapper::toDomain)
                .toList();
    }

    @Override
    public boolean save(Tecnologia tecnologia) {
        TecnologiaEntity entity = TecnologiaMapper.toEntity(tecnologia);
        jpa.save(entity);
        return true;
    }

    @Override
    public boolean existsById(Long id) {
        return jpa.existsById(id);
    }
}
