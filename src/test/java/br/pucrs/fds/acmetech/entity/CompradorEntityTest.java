package br.pucrs.fds.acmetech.entity;

import br.pucrs.fds.acmetech.infrastructure.persistence.entity.CompradorEntity;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.VendaEntity;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CompradorEntityTest {

    @Test
    void builder_and_setters_work() {
        VendaEntity v1 = VendaEntity.builder().num(1L).valorFinal(10.0).build();
        VendaEntity v2 = VendaEntity.builder().num(2L).valorFinal(20.0).build();

        CompradorEntity c = CompradorEntity.builder()
                .cod(42L)
                .nome("John")
                .pais("BR")
                .email("john@example.com")
                .vendas(List.of(v1, v2))
                .build();

        assertEquals(42L, c.getCod());
        assertEquals("John", c.getNome());
        assertEquals("BR", c.getPais());
        assertEquals("john@example.com", c.getEmail());
        assertNotNull(c.getVendas());
        assertEquals(2, c.getVendas().size());

        // mutate using setters
        c.setNome("Jane");
        c.setPais("AR");
        c.setEmail("jane@x.com");

        assertEquals("Jane", c.getNome());
        assertEquals("AR", c.getPais());
        assertEquals("jane@x.com", c.getEmail());
    }

    @Test
    void noArgs_constructor_and_defaults() {
        CompradorEntity c = new CompradorEntity();
        assertNull(c.getNome());
        assertNull(c.getPais());
        assertNull(c.getEmail());
    }
}
