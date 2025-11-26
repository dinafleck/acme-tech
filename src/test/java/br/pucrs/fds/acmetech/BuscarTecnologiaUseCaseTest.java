package br.pucrs.fds.acmetech;

import br.pucrs.fds.acmetech.application.usecase.BuscarTecnologiaUseCase;
import br.pucrs.fds.acmetech.domain.model.Tecnologia;
import br.pucrs.fds.acmetech.domain.repository.TecnologiaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BuscarTecnologiaUseCaseTest {

    @Mock
    private TecnologiaRepository tecnologiaRepository;

    @InjectMocks
    private BuscarTecnologiaUseCase useCase;

    private Tecnologia t;

    @BeforeEach
    void setup() {
        t = new Tecnologia(10L, "M", "D", 123.0, 0, 0, null);
    }

    @Test
    void deveRetornarTecnologiaQuandoExistir() {
        when(tecnologiaRepository.findById(10L)).thenReturn(Optional.of(t));

        Tecnologia found = useCase.executar(10L);

        assertNotNull(found);
        assertEquals(t, found);
    }

    @Test
    void deveLancarExcecaoQuandoNaoExistir() {
        when(tecnologiaRepository.findById(99L)).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> useCase.executar(99L)
        );

        assertTrue(ex.getMessage().contains("Tecnologia não encontrada"));
    }
}
