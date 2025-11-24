package br.pucrs.fds.acmetech.domain.repository;

import br.pucrs.fds.acmetech.domain.model.Venda;
import java.util.List;
import java.util.Optional;

public interface VendaRepository {

    Optional<Venda> findByNum(Long num);

    List<Venda> findAll();

    boolean save(Venda venda);

    void removeLogically(Long num);

    List<Venda> findByComprador(Long codComprador);
}
