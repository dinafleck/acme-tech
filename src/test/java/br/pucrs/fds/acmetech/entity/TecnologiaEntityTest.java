package br.pucrs.fds.acmetech.entity;

import br.pucrs.fds.acmetech.infrastructure.persistence.entity.FornecedorEntity;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.TecnologiaEntity;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TecnologiaEntityTest {

    @Test
    void builder_and_fornecedor_association() {
        FornecedorEntity f = FornecedorEntity.builder().cod(100L).nome("F").build();

        TecnologiaEntity t = TecnologiaEntity.builder()
                .id(7L)
                .modelo("M")
                .descricao("D")
                .valorBase(11.5)
                .peso(2.2)
                .temperatura(33.3)
                .fornecedor(f)
                .build();

        assertEquals(7L, t.getId());
        assertEquals("M", t.getModelo());
        assertEquals(11.5, t.getValorBase());
        assertNotNull(t.getFornecedor());
        assertEquals(100L, t.getFornecedor().getCod());

        // mutate
        t.setModelo("MX");
        t.setValorBase(99.9);

        assertEquals("MX", t.getModelo());
        assertEquals(99.9, t.getValorBase());
    }

    @Test
    void noArgs_constructor() {
        TecnologiaEntity t = new TecnologiaEntity();
        assertEquals(0.0, t.getValorBase());
    }
}
