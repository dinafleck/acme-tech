package br.pucrs.fds.acmetech.adapter;

import br.pucrs.fds.acmetech.domain.model.Comprador;
import br.pucrs.fds.acmetech.infrastructure.persistence.adapter.CompradorRepositoryImpl;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.CompradorEntity;
import br.pucrs.fds.acmetech.infrastructure.persistence.repository.CompradorJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CompradorRepositoryImplTest {

    @Mock
    private CompradorJpaRepository jpa;

    @InjectMocks
    private CompradorRepositoryImpl impl;

    private CompradorEntity entity;

    @BeforeEach
    void setup() {
        entity = CompradorEntity.builder()
                .cod(55L)
                .nome("C55")
                .pais("BR")
                .email("c55@x.com")
                .build();
    }

    @Test
    void findById_mapsEntityToDomain() {
        when(jpa.findById(55L)).thenReturn(Optional.of(entity));

        Optional<Comprador> opt = impl.findById(55L);

        assertTrue(opt.isPresent());
        Comprador c = opt.get();
        assertEquals(entity.getCod(), c.getCod());
        assertEquals(entity.getNome(), c.getNome());
    }

    @Test
    void findAll_mapsEntities() {
        when(jpa.findAll()).thenReturn(List.of(entity));

        List<Comprador> all = impl.findAll();

        assertEquals(1, all.size());
        assertEquals(entity.getCod(), all.get(0).getCod());
    }

    @Test
    void save_convertsAndCallsJpa() {
        Comprador domain = new Comprador(55L, "C55", "BR", "c55@x.com");

        when(jpa.save(any(CompradorEntity.class))).thenReturn(entity);

        boolean r = impl.save(domain);

        assertTrue(r);

        ArgumentCaptor<CompradorEntity> captor = ArgumentCaptor.forClass(CompradorEntity.class);
        verify(jpa).save(captor.capture());
        CompradorEntity saved = captor.getValue();
        assertEquals(domain.getCod(), saved.getCod());
    }

    @Test
    void existsById_delegatesToJpa() {
        when(jpa.existsById(77L)).thenReturn(true);

        boolean r = impl.existsById(77L);

        assertTrue(r);
    }
}
