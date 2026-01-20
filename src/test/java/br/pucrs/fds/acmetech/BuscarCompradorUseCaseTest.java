package br.pucrs.fds.acmetech;

import br.pucrs.fds.acmetech.application.usecase.BuscarCompradorUseCase;
import br.pucrs.fds.acmetech.domain.model.Comprador;
import br.pucrs.fds.acmetech.domain.repository.CompradorRepository;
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
class BuscarCompradorUseCaseTest {

    @Mock
    private CompradorRepository compradorRepository;

    @InjectMocks
    private BuscarCompradorUseCase useCase;

    private Comprador comprador;

    @BeforeEach
    void setup() {
        comprador = new Comprador();
        comprador.setCod(1L);
        comprador.setNome("Cliente Busca");
    }

    @Test
    void deveRetornarCompradorQuandoExistir() {
        when(compradorRepository.findById(1L)).thenReturn(Optional.of(comprador));

        Comprador encontrado = useCase.executar(1L);

        assertNotNull(encontrado);
        assertEquals(comprador, encontrado);
    }

    @Test
    void deveLancarExcecaoQuandoNaoExistir() {
        when(compradorRepository.findById(2L)).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> useCase.executar(2L)
        );

        assertTrue(ex.getMessage().contains("Comprador não encontrado"));
    }
}
