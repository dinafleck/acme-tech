package br.pucrs.fds.acmetech.mapper;

import br.pucrs.fds.acmetech.domain.model.Tecnologia;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.FornecedorEntity;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.TecnologiaEntity;
import br.pucrs.fds.acmetech.interfaceadapters.mapper.TecnologiaMapper;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class TecnologiaMapperTest {

    @Test
    void toDomain_and_toEntity_withFornecedor() {
        FornecedorEntity fEnt = FornecedorEntity.builder()
                .cod(7L)
                .nome("F7")
                .dataFundacao(LocalDate.of(2010,5,5))
                .build();

        TecnologiaEntity tEnt = TecnologiaEntity.builder()
                .id(11L)
                .modelo("M")
                .descricao("D")
                .valorBase(123.45)
                .peso(1.2)
                .temperatura(30.0)
                .fornecedor(fEnt)
                .build();

        Tecnologia domain = TecnologiaMapper.toDomain(tEnt);

        assertNotNull(domain);
        assertEquals(11L, domain.getId());
        assertEquals("M", domain.getModelo());
        assertEquals(123.45, domain.getValorBase());
        assertNotNull(domain.getFornecedor());
        assertEquals(7L, domain.getFornecedor().getCod());

        TecnologiaEntity e2 = TecnologiaMapper.toEntity(domain);
        assertNotNull(e2);
        assertEquals(tEnt.getId(), e2.getId());
        assertNotNull(e2.getFornecedor());
        assertEquals(fEnt.getCod(), e2.getFornecedor().getCod());
    }

    @Test
    void mapsNullToNull() {
        assertNull(TecnologiaMapper.toDomain(null));
        assertNull(TecnologiaMapper.toEntity(null));
    }
}
