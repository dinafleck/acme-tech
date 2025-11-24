package br.pucrs.fds.acmetech.domain.repository;

import br.pucrs.fds.acmetech.domain.model.Comprador;
import java.util.List;
import java.util.Optional;

public interface CompradorRepository {

    Optional<Comprador> findById(Long id);

    List<Comprador> findAll();

    boolean save(Comprador comprador);

    boolean existsById(Long id);
}
