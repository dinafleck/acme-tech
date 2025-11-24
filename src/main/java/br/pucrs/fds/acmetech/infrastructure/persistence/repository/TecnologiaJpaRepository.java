package br.pucrs.fds.acmetech.infrastructure.persistence.repository;

import br.pucrs.fds.acmetech.infrastructure.persistence.entity.TecnologiaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TecnologiaJpaRepository extends JpaRepository<TecnologiaEntity, Long> {
}
