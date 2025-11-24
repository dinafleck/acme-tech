package br.pucrs.fds.acmetech.infrastructure.persistence.repository;

import br.pucrs.fds.acmetech.infrastructure.persistence.entity.VendaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VendaJpaRepository extends JpaRepository<VendaEntity, Long> {

    List<VendaEntity> findByCompradorCod(Long codComprador);
}
