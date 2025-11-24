package br.pucrs.fds.acmetech.infrastructure.persistence.adapter;

import br.pucrs.fds.acmetech.domain.model.Venda;
import br.pucrs.fds.acmetech.domain.repository.VendaRepository;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.VendaEntity;
import br.pucrs.fds.acmetech.infrastructure.persistence.repository.VendaJpaRepository;
import br.pucrs.fds.acmetech.interfaceadapters.mapper.VendaMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class VendaRepositoryImpl implements VendaRepository {

    private final VendaJpaRepository jpa;

    public VendaRepositoryImpl(VendaJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Optional<Venda> findByNum(Long num) {
        return jpa.findById(num).map(VendaMapper::toDomain);
    }

    @Override
    public List<Venda> findAll() {
        return jpa.findAll().stream()
                .map(VendaMapper::toDomain)
                .toList();
    }

    @Override
    public boolean save(Venda venda) {
        VendaEntity entity = VendaMapper.toEntity(venda);
        jpa.save(entity);
        return true;
    }

    @Override
    public void removeLogically(Long num) {
        jpa.findById(num).ifPresent(entity -> {
            entity.setRemovida(true);
            jpa.save(entity);
        });
    }

    @Override
    public List<Venda> findByComprador(Long codComprador) {
        return jpa.findByCompradorCod(codComprador).stream()
                .map(VendaMapper::toDomain)
                .toList();
    }
}
