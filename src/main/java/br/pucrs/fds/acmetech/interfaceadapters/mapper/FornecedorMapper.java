package br.pucrs.fds.acmetech.interfaceadapters.mapper;

import br.pucrs.fds.acmetech.domain.model.Fornecedor;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.FornecedorEntity;

public class FornecedorMapper {

    private FornecedorMapper() {
    }

    public static Fornecedor toDomain(FornecedorEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Fornecedor(
                entity.getCod(),
                entity.getNome(),
                entity.getDataFundacao(),
                entity.getArea()
        );
    }

    public static FornecedorEntity toEntity(Fornecedor domain) {
        if (domain == null) {
            return null;
        }
        return FornecedorEntity.builder()
                .cod(domain.getCod())
                .nome(domain.getNome())
                .dataFundacao(domain.getDataFundacao())
                .area(domain.getArea())
                .build();
    }
}
