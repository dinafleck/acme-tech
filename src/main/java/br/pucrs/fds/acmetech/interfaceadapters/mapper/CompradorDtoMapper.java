package br.pucrs.fds.acmetech.interfaceadapters.mapper;

import br.pucrs.fds.acmetech.domain.model.Comprador;
import br.pucrs.fds.acmetech.interfaceadapters.dto.CompradorDTO;

public class CompradorDtoMapper {

    private CompradorDtoMapper() {
    }

    public static CompradorDTO toDto(Comprador domain) {
        if (domain == null) return null;

        CompradorDTO dto = new CompradorDTO();
        dto.setCod(domain.getCod());
        dto.setNome(domain.getNome());
        dto.setPais(domain.getPais());
        dto.setEmail(domain.getEmail());
        return dto;
    }

    public static Comprador toDomain(CompradorDTO dto) {
        if (dto == null) return null;

        Comprador comprador = new Comprador();
        comprador.setCod(dto.getCod());
        comprador.setNome(dto.getNome());
        comprador.setPais(dto.getPais());
        comprador.setEmail(dto.getEmail());
        return comprador;
    }
}
