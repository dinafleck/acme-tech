package br.pucrs.fds.acmetech.interfaceadapters.mapper;

import br.pucrs.fds.acmetech.domain.model.Tecnologia;
import br.pucrs.fds.acmetech.interfaceadapters.dto.TecnologiaDTO;

public class TecnologiaDtoMapper {

    private TecnologiaDtoMapper() {
    }

    public static TecnologiaDTO toDto(Tecnologia domain) {
        if (domain == null) {
            return null;
        }
        TecnologiaDTO dto = new TecnologiaDTO();
        dto.setId(domain.getId());
        dto.setModelo(domain.getModelo());
        dto.setDescricao(domain.getDescricao());
        dto.setValorBase(domain.getValorBase());
        dto.setPeso(domain.getPeso());
        dto.setTemperatura(domain.getTemperatura());
        if (domain.getFornecedor() != null) {
            dto.setCodFornecedor(domain.getFornecedor().getCod());
        }
        return dto;
    }

    public static Tecnologia toDomain(TecnologiaDTO dto) {
        if (dto == null) {
            return null;
        }
        Tecnologia tecnologia = new Tecnologia();
        tecnologia.setId(dto.getId());
        tecnologia.setModelo(dto.getModelo());
        tecnologia.setDescricao(dto.getDescricao());
        tecnologia.setValorBase(dto.getValorBase());
        tecnologia.setPeso(dto.getPeso());
        tecnologia.setTemperatura(dto.getTemperatura());
        // fornecedor será associado no use case usando codFornecedor
        return tecnologia;
    }
}
