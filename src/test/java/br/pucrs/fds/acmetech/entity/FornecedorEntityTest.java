package br.pucrs.fds.acmetech.entity;

import br.pucrs.fds.acmetech.domain.enums.Area;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.FornecedorEntity;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.TecnologiaEntity;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FornecedorEntityTest {

    @Test
    void builder_and_nested_list() {
        TecnologiaEntity t1 = TecnologiaEntity.builder().id(101L).modelo("X").build();

        FornecedorEntity f = FornecedorEntity.builder()
                .cod(11L)
                .nome("ACME")
                .dataFundacao(LocalDate.of(1990, 1, 1))
                .area(Area.TI)
                .tecnologias(List.of(t1))
                .build();

        assertEquals(11L, f.getCod());
        assertEquals("ACME", f.getNome());
        assertEquals(LocalDate.of(1990, 1, 1), f.getDataFundacao());
        assertEquals(Area.TI, f.getArea());
        assertNotNull(f.getTecnologias());
        assertEquals(1, f.getTecnologias().size());

        f.setNome("ACME2");
        f.setArea(Area.ANDROIDES);

        assertEquals("ACME2", f.getNome());
        assertEquals(Area.ANDROIDES, f.getArea());
    }

    @Test
    void noArgs_and_defaults() {
        FornecedorEntity f = new FornecedorEntity();
        assertNull(f.getNome());
        assertNull(f.getArea());
    }
}
