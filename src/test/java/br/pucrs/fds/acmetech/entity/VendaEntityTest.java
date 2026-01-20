package br.pucrs.fds.acmetech.entity;

import br.pucrs.fds.acmetech.infrastructure.persistence.entity.CompradorEntity;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.TecnologiaEntity;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.VendaEntity;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class VendaEntityTest {

    @Test
    void builder_and_flags() {
        CompradorEntity c = CompradorEntity.builder().cod(55L).nome("C").build();
        TecnologiaEntity t = TecnologiaEntity.builder().id(66L).modelo("TM").build();

        VendaEntity v = VendaEntity.builder()
                .num(1000L)
                .data(LocalDate.of(2024, 12, 25))
                .valorFinal(250.5)
                .removida(false)
                .comprador(c)
                .tecnologia(t)
                .build();

        assertEquals(1000L, v.getNum());
        assertEquals(LocalDate.of(2024, 12, 25), v.getData());
        assertEquals(250.5, v.getValorFinal());
        assertFalse(v.isRemovida());
        assertNotNull(v.getComprador());
        assertNotNull(v.getTecnologia());

        v.setRemovida(true);
        assertTrue(v.isRemovida());
    }

    @Test
    void default_noArgs() {
        VendaEntity v = new VendaEntity();
        assertFalse(v.isRemovida()); // default primitive false
    }
}
