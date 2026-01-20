package br.pucrs.fds.acmetech.adapter;

import br.pucrs.fds.acmetech.domain.enums.Area;
import br.pucrs.fds.acmetech.domain.model.Fornecedor;
import br.pucrs.fds.acmetech.infrastructure.persistence.adapter.FornecedorRepositoryImpl;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.FornecedorEntity;
import br.pucrs.fds.acmetech.infrastructure.persistence.repository.FornecedorJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FornecedorRepositoryImplTest {

    @Mock
    private FornecedorJpaRepository jpa;

    @InjectMocks
    private FornecedorRepositoryImpl impl;

    private FornecedorEntity entity;

    @BeforeEach
    void setup() {
        entity = FornecedorEntity.builder()
                .cod(99L)
                .nome("F99")
                .dataFundacao(LocalDate.of(2011,1,1))
                .area(Area.ANDROIDES)
                .build();
    }

    @Test
    void findById_and_findAll() {
        when(jpa.findById(99L)).thenReturn(Optional.of(entity));
        when(jpa.findAll()).thenReturn(List.of(entity));

        Optional<Fornecedor> opt = impl.findById(99L);
        assertTrue(opt.isPresent());
        assertEquals(entity.getCod(), opt.get().getCod());

        var all = impl.findAll();
        assertEquals(1, all.size());
    }

    @Test
    void save_and_exists() {
        Fornecedor f = new Fornecedor(99L, "F99", LocalDate.now(), Area.ANDROIDES);

        when(jpa.save(any(FornecedorEntity.class))).thenReturn(entity);
        when(jpa.existsById(99L)).thenReturn(true);

        boolean r = impl.save(f);
        assertTrue(r);

        ArgumentCaptor<FornecedorEntity> captor = ArgumentCaptor.forClass(FornecedorEntity.class);
        verify(jpa).save(captor.capture());

        assertTrue(impl.existsById(99L));
    }
}
