package br.pucrs.fds.acmetech.interfaceadapters.mapper;

import br.pucrs.fds.acmetech.domain.model.Venda;
import br.pucrs.fds.acmetech.interfaceadapters.dto.VendaDTO;

public class VendaDtoMapper {

    private VendaDtoMapper() {
    }

    public static VendaDTO toDto(Venda domain) {
        if (domain == null) return null;

        VendaDTO dto = new VendaDTO();
        dto.setNum(domain.getNum());
        dto.setData(domain.getData());
        dto.setValorFinal(domain.getValorFinal());
        dto.setRemovida(domain.isRemovida());

        if (domain.getComprador() != null) {
            dto.setCodComprador(domain.getComprador().getCod());
        }
        if (domain.getTecnologia() != null) {
            dto.setTecnologiaId(domain.getTecnologia().getId());
        }

        return dto;
    }

    public static Venda toDomain(VendaDTO dto) {
        if (dto == null) return null;

        Venda venda = new Venda();
        venda.setNum(dto.getNum());
        venda.setData(dto.getData());
        venda.setValorFinal(dto.getValorFinal());
        venda.setRemovida(dto.isRemovida());
        // Comprador e Tecnologia serão associados no use case usando
        // dto.getCodComprador() e dto.getTecnologiaId()
        return venda;
    }
}
