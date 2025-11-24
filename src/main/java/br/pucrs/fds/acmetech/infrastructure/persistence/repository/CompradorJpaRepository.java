package br.pucrs.fds.acmetech.infrastructure.persistence.repository;

import br.pucrs.fds.acmetech.infrastructure.persistence.entity.CompradorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompradorJpaRepository extends JpaRepository<CompradorEntity, Long> {
}
