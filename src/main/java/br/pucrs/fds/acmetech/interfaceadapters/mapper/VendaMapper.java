package br.pucrs.fds.acmetech.interfaceadapters.mapper;

import br.pucrs.fds.acmetech.domain.model.Venda;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.VendaEntity;

public class VendaMapper {

    private VendaMapper() {
    }

    public static Venda toDomain(VendaEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Venda(
                entity.getNum(),
                entity.getData(),
                entity.getValorFinal(),
                CompradorMapper.toDomain(entity.getComprador()),
                TecnologiaMapper.toDomain(entity.getTecnologia()),
                entity.isRemovida()
        );
    }

    public static VendaEntity toEntity(Venda domain) {
        if (domain == null) {
            return null;
        }
        return VendaEntity.builder()
                .num(domain.getNum())
                .data(domain.getData())
                .valorFinal(domain.getValorFinal())
                .removida(domain.isRemovida())
                .comprador(CompradorMapper.toEntity(domain.getComprador()))
                .tecnologia(TecnologiaMapper.toEntity(domain.getTecnologia()))
                .build();
    }
}
