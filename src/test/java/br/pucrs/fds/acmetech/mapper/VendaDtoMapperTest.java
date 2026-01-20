package br.pucrs.fds.acmetech.mapper;

import br.pucrs.fds.acmetech.domain.model.Comprador;
import br.pucrs.fds.acmetech.domain.model.Tecnologia;
import br.pucrs.fds.acmetech.domain.model.Venda;
import br.pucrs.fds.acmetech.interfaceadapters.dto.VendaDTO;
import br.pucrs.fds.acmetech.interfaceadapters.mapper.VendaDtoMapper;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class VendaDtoMapperTest {

    @Test
    void toDto_and_toDomain() {
        Venda domain = new Venda(2L, LocalDate.of(2025,1,1), 33.3, new Comprador(), new Tecnologia(), true);

        VendaDTO dto = VendaDtoMapper.toDto(domain);
        assertNotNull(dto);
        assertEquals(2L, dto.getNum());
        assertTrue(dto.isRemovida());

        Venda d2 = VendaDtoMapper.toDomain(dto);
        assertNotNull(d2);
        assertEquals(dto.getNum(), d2.getNum());
    }

    @Test
    void mapsNullToNull() {
        assertNull(VendaDtoMapper.toDto(null));
        assertNull(VendaDtoMapper.toDomain(null));
    }
}
