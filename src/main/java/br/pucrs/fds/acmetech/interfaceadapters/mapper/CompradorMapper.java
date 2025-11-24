package br.pucrs.fds.acmetech.interfaceadapters.mapper;

import br.pucrs.fds.acmetech.domain.model.Comprador;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.CompradorEntity;

public class CompradorMapper {

    private CompradorMapper() {
    }

    public static Comprador toDomain(CompradorEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Comprador(
                entity.getCod(),
                entity.getNome(),
                entity.getPais(),
                entity.getEmail()
        );
    }

    public static CompradorEntity toEntity(Comprador domain) {
        if (domain == null) {
            return null;
        }
        return CompradorEntity.builder()
                .cod(domain.getCod())
                .nome(domain.getNome())
                .pais(domain.getPais())
                .email(domain.getEmail())
                .build();
    }
}
