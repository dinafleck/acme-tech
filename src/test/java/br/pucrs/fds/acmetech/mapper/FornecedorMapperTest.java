package br.pucrs.fds.acmetech.mapper;

import br.pucrs.fds.acmetech.domain.enums.Area;
import br.pucrs.fds.acmetech.domain.model.Fornecedor;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.FornecedorEntity;
import br.pucrs.fds.acmetech.interfaceadapters.mapper.FornecedorMapper;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class FornecedorMapperTest {

    @Test
    void toDomain_and_toEntity_roundtrip() {
        FornecedorEntity entity = FornecedorEntity.builder()
                .cod(3L)
                .nome("Forn")
                .dataFundacao(LocalDate.of(2000,1,1))
                .area(Area.TI)
                .build();

        Fornecedor domain = FornecedorMapper.toDomain(entity);

        assertNotNull(domain);
        assertEquals(3L, domain.getCod());
        assertEquals("Forn", domain.getNome());
        assertEquals(LocalDate.of(2000,1,1), domain.getDataFundacao());
        assertEquals(Area.TI, domain.getArea());

        FornecedorEntity e2 = FornecedorMapper.toEntity(domain);
        assertNotNull(e2);
        assertEquals(entity.getCod(), e2.getCod());
        assertEquals(entity.getArea(), e2.getArea());
    }

    @Test
    void mapsNullToNull() {
        assertNull(FornecedorMapper.toDomain(null));
        assertNull(FornecedorMapper.toEntity(null));
    }
}
