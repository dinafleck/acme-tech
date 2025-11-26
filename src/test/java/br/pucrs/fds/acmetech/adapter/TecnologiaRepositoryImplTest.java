package br.pucrs.fds.acmetech.adapter;

import br.pucrs.fds.acmetech.domain.model.Fornecedor;
import br.pucrs.fds.acmetech.domain.model.Tecnologia;
import br.pucrs.fds.acmetech.infrastructure.persistence.adapter.TecnologiaRepositoryImpl;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.FornecedorEntity;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.TecnologiaEntity;
import br.pucrs.fds.acmetech.infrastructure.persistence.repository.TecnologiaJpaRepository;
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
class TecnologiaRepositoryImplTest {

    @Mock
    private TecnologiaJpaRepository jpa;

    @InjectMocks
    private TecnologiaRepositoryImpl impl;

    private TecnologiaEntity entity;

    @BeforeEach
    void setup() {
        FornecedorEntity f = FornecedorEntity.builder().cod(5L).nome("F5").build();
        entity = TecnologiaEntity.builder()
                .id(22L)
                .modelo("M")
                .descricao("D")
                .valorBase(42.0)
                .fornecedor(f)
                .build();
    }

    @Test
    void findById_and_findAll() {
        when(jpa.findById(22L)).thenReturn(Optional.of(entity));
        when(jpa.findAll()).thenReturn(List.of(entity));

        Optional<Tecnologia> opt = impl.findById(22L);
        assertTrue(opt.isPresent());
        assertEquals(entity.getId(), opt.get().getId());

        var all = impl.findAll();
        assertEquals(1, all.size());
    }

    @Test
    void save_and_exists() {
        Tecnologia t = new Tecnologia(22L, "M", "D", 42.0, 0,0, new Fornecedor());

        when(jpa.save(any(TecnologiaEntity.class))).thenReturn(entity);
        when(jpa.existsById(22L)).thenReturn(true);

        boolean r = impl.save(t);
        assertTrue(r);

        ArgumentCaptor<TecnologiaEntity> captor = ArgumentCaptor.forClass(TecnologiaEntity.class);
        verify(jpa).save(captor.capture());

        assertTrue(impl.existsById(22L));
    }
}
