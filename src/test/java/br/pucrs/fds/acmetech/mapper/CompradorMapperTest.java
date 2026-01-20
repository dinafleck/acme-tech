package br.pucrs.fds.acmetech.mapper;

import br.pucrs.fds.acmetech.interfaceadapters.mapper.CompradorMapper;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.CompradorEntity;
import br.pucrs.fds.acmetech.domain.model.Comprador;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CompradorMapperTest {

    @Test
    void toDomain_mapsEntityToDomain() {
        CompradorEntity entity = CompradorEntity.builder()
                .cod(1L)
                .nome("Nome X")
                .pais("BR")
                .email("x@x.com")
                .build();

        Comprador domain = CompradorMapper.toDomain(entity);

        assertNotNull(domain);
        assertEquals(1L, domain.getCod());
        assertEquals("Nome X", domain.getNome());
        assertEquals("BR", domain.getPais());
        assertEquals("x@x.com", domain.getEmail());
    }

    @Test
    void toEntity_mapsDomainToEntity() {
        Comprador domain = new Comprador(2L, "Nome Y", "AR", "y@y.com");

        CompradorEntity entity = CompradorMapper.toEntity(domain);

        assertNotNull(entity);
        assertEquals(2L, entity.getCod());
        assertEquals("Nome Y", entity.getNome());
        assertEquals("AR", entity.getPais());
        assertEquals("y@y.com", entity.getEmail());
    }

    @Test
    void mapsNullToNull() {
        assertNull(CompradorMapper.toDomain(null));
        assertNull(CompradorMapper.toEntity(null));
    }
}
