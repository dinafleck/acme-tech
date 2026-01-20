package br.pucrs.fds.acmetech;

import br.pucrs.fds.acmetech.application.usecase.BuscarVendaUseCase;
import br.pucrs.fds.acmetech.domain.model.Venda;
import br.pucrs.fds.acmetech.domain.repository.VendaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BuscarVendaUseCaseTest {

    @Mock
    private VendaRepository vendaRepository;

    @InjectMocks
    private BuscarVendaUseCase useCase;

    private Venda venda;

    @BeforeEach
    void setup() {
        venda = new Venda(100L, LocalDate.now(), 10.0, null, null, false);
    }

    @Test
    void deveRetornarVendaQuandoExistir() {
        when(vendaRepository.findByNum(100L)).thenReturn(Optional.of(venda));

        Venda found = useCase.executar(100L);

        assertNotNull(found);
        assertEquals(venda, found);
    }

    @Test
    void deveLancarExcecaoQuandoNaoExistir() {
        when(vendaRepository.findByNum(200L)).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> useCase.executar(200L)
        );

        assertTrue(ex.getMessage().contains("Venda não encontrada"));
    }
}
