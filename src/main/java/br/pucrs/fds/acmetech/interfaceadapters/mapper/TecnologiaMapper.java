package br.pucrs.fds.acmetech.interfaceadapters.mapper;

import br.pucrs.fds.acmetech.domain.model.Tecnologia;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.TecnologiaEntity;

public class TecnologiaMapper {

    private TecnologiaMapper() {
    }

    public static Tecnologia toDomain(TecnologiaEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Tecnologia(
                entity.getId(),
                entity.getModelo(),
                entity.getDescricao(),
                entity.getValorBase(),
                entity.getPeso(),
                entity.getTemperatura(),
                FornecedorMapper.toDomain(entity.getFornecedor())
        );
    }

    public static TecnologiaEntity toEntity(Tecnologia domain) {
        if (domain == null) {
            return null;
        }
        return TecnologiaEntity.builder()
                .id(domain.getId())
                .modelo(domain.getModelo())
                .descricao(domain.getDescricao())
                .valorBase(domain.getValorBase())
                .peso(domain.getPeso())
                .temperatura(domain.getTemperatura())
                .fornecedor(FornecedorMapper.toEntity(domain.getFornecedor()))
                .build();
    }
}