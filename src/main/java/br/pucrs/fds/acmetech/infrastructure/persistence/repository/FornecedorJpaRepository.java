package br.pucrs.fds.acmetech.infrastructure.persistence.repository;

import br.pucrs.fds.acmetech.infrastructure.persistence.entity.FornecedorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FornecedorJpaRepository extends JpaRepository<FornecedorEntity, Long> {
}
