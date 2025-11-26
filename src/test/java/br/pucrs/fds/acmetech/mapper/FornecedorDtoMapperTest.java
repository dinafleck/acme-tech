package br.pucrs.fds.acmetech.mapper;

import br.pucrs.fds.acmetech.domain.enums.Area;
import br.pucrs.fds.acmetech.domain.model.Fornecedor;
import br.pucrs.fds.acmetech.interfaceadapters.dto.FornecedorDTO;
import br.pucrs.fds.acmetech.interfaceadapters.mapper.FornecedorDtoMapper;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class FornecedorDtoMapperTest {

    @Test
    void toDto_and_toDomain() {
        Fornecedor domain = new Fornecedor(5L, "F5", LocalDate.of(2015,2,3), Area.ALIMENTOS);

        FornecedorDTO dto = FornecedorDtoMapper.toDto(domain);
        assertNotNull(dto);
        assertEquals(5L, dto.getCod());
        assertEquals(Area.ALIMENTOS, dto.getArea());

        Fornecedor d2 = FornecedorDtoMapper.toDomain(dto);
        assertNotNull(d2);
        assertEquals(dto.getCod(), d2.getCod());
    }

    @Test
    void mapsNullToNull() {
        assertNull(FornecedorDtoMapper.toDto(null));
        assertNull(FornecedorDtoMapper.toDomain(null));
    }
}
