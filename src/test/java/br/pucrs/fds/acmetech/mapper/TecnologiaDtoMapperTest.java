package br.pucrs.fds.acmetech.mapper;

import br.pucrs.fds.acmetech.domain.model.Fornecedor;
import br.pucrs.fds.acmetech.domain.model.Tecnologia;
import br.pucrs.fds.acmetech.interfaceadapters.dto.TecnologiaDTO;
import br.pucrs.fds.acmetech.interfaceadapters.mapper.TecnologiaDtoMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TecnologiaDtoMapperTest {

    @Test
    void toDto_and_toDomain() {
        Fornecedor f = new Fornecedor(9L, "F9", null, null);
        Tecnologia domain = new Tecnologia(12L, "M", "D", 42.0, 1.0, 2.0, f);

        TecnologiaDTO dto = TecnologiaDtoMapper.toDto(domain);
        assertNotNull(dto);
        assertEquals(12L, dto.getId());
        assertEquals(9L, dto.getCodFornecedor());

        Tecnologia d2 = TecnologiaDtoMapper.toDomain(dto);
        assertNotNull(d2);
        assertEquals(dto.getId(), d2.getId());
    }

    @Test
    void mapsNullToNull() {
        assertNull(TecnologiaDtoMapper.toDto(null));
        assertNull(TecnologiaDtoMapper.toDomain(null));
    }
}
