package br.pucrs.fds.acmetech.interfaceadapters.mapper;

import br.pucrs.fds.acmetech.domain.model.Fornecedor;
import br.pucrs.fds.acmetech.interfaceadapters.dto.FornecedorDTO;

public class FornecedorDtoMapper {

    private FornecedorDtoMapper() {
    }

    public static FornecedorDTO toDto(Fornecedor domain) {
        if (domain == null) return null;

        FornecedorDTO dto = new FornecedorDTO();
        dto.setCod(domain.getCod());
        dto.setNome(domain.getNome());
        dto.setDataFundacao(domain.getDataFundacao());
        dto.setArea(domain.getArea());
        return dto;
    }

    public static Fornecedor toDomain(FornecedorDTO dto) {
        if (dto == null) return null;

        Fornecedor fornecedor = new Fornecedor();
        fornecedor.setCod(dto.getCod());
        fornecedor.setNome(dto.getNome());
        fornecedor.setDataFundacao(dto.getDataFundacao());
        fornecedor.setArea(dto.getArea());
        return fornecedor;
    }
}
