package br.pucrs.fds.acmetech.adapter;

import br.pucrs.fds.acmetech.domain.model.Comprador;
import br.pucrs.fds.acmetech.domain.model.Tecnologia;
import br.pucrs.fds.acmetech.domain.model.Venda;
import br.pucrs.fds.acmetech.infrastructure.persistence.adapter.VendaRepositoryImpl;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.CompradorEntity;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.TecnologiaEntity;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.VendaEntity;
import br.pucrs.fds.acmetech.infrastructure.persistence.repository.VendaJpaRepository;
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
class VendaRepositoryImplTest {

    @Mock
    private VendaJpaRepository jpa;

    @InjectMocks
    private VendaRepositoryImpl impl;

    private VendaEntity entity;

    @BeforeEach
    void setup() {
        CompradorEntity c = CompradorEntity.builder().cod(1L).nome("C").build();
        TecnologiaEntity t = TecnologiaEntity.builder().id(2L).modelo("T").build();

        entity = VendaEntity.builder()
                .num(500L)
                .data(LocalDate.now())
                .valorFinal(10.0)
                .removida(false)
                .comprador(c)
                .tecnologia(t)
                .build();
    }

    @Test
    void findByNum_and_findAll() {
        when(jpa.findById(500L)).thenReturn(Optional.of(entity));
        when(jpa.findAll()).thenReturn(List.of(entity));

        Optional<Venda> opt = impl.findByNum(500L);
        assertTrue(opt.isPresent());
        assertEquals(entity.getNum(), opt.get().getNum());

        var all = impl.findAll();
        assertEquals(1, all.size());
    }

    @Test
    void save_and_findByComprador() {
        Venda v = new Venda(500L, LocalDate.now(), 10.0, new Comprador(), new Tecnologia(), false);

        when(jpa.save(any(VendaEntity.class))).thenReturn(entity);
        when(jpa.findByCompradorCod(1L)).thenReturn(List.of(entity));

        boolean r = impl.save(v);
        assertTrue(r);

        ArgumentCaptor<VendaEntity> captor = ArgumentCaptor.forClass(VendaEntity.class);
        verify(jpa).save(captor.capture());

        var compras = impl.findByComprador(1L);
        assertEquals(1, compras.size());
    }

    @Test
    void removeLogically_setsRemovidaAndSaves() {
        when(jpa.findById(500L)).thenReturn(Optional.of(entity));

        impl.removeLogically(500L);

        ArgumentCaptor<VendaEntity> captor = ArgumentCaptor.forClass(VendaEntity.class);
        verify(jpa).save(captor.capture());
        assertTrue(captor.getValue().isRemovida());
    }
}
