package br.pucrs.fds.acmetech.domain.repository;

import br.pucrs.fds.acmetech.domain.model.Tecnologia;
import java.util.List;
import java.util.Optional;

public interface TecnologiaRepository {

    Optional<Tecnologia> findById(Long id);

    List<Tecnologia> findAll();

    boolean save(Tecnologia tecnologia);

    boolean existsById(Long id);
}
