package br.pucrs.fds.acmetech.mapper;

import br.pucrs.fds.acmetech.domain.model.Comprador;
import br.pucrs.fds.acmetech.interfaceadapters.dto.CompradorDTO;
import br.pucrs.fds.acmetech.interfaceadapters.mapper.CompradorDtoMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CompradorDtoMapperTest {

    @Test
    void toDto_and_toDomain() {
        Comprador domain = new Comprador(7L, "C", "BR", "c@c.com");

        CompradorDTO dto = CompradorDtoMapper.toDto(domain);
        assertNotNull(dto);
        assertEquals(7L, dto.getCod());
        assertEquals("C", dto.getNome());

        Comprador d2 = CompradorDtoMapper.toDomain(dto);
        assertNotNull(d2);
        assertEquals(dto.getCod(), d2.getCod());
    }

    @Test
    void mapsNullToNull() {
        assertNull(CompradorDtoMapper.toDto(null));
        assertNull(CompradorDtoMapper.toDomain(null));
    }
}
