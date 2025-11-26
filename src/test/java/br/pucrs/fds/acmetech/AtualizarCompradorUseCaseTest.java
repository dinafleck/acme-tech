package br.pucrs.fds.acmetech;

import br.pucrs.fds.acmetech.application.usecase.AtualizarCompradorUseCase;
import br.pucrs.fds.acmetech.domain.model.Comprador;
import br.pucrs.fds.acmetech.domain.repository.CompradorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AtualizarCompradorUseCaseTest {

    @Mock
    private CompradorRepository compradorRepository;

    @InjectMocks
    private AtualizarCompradorUseCase useCase;

    private Comprador existente;

    @BeforeEach
    void setup() {
        existente = new Comprador();
        existente.setCod(1L);
        existente.setNome("Nome Antigo");
        existente.setPais("Brasil");
        existente.setEmail("old@example.com");
    }

    @Test
    void deveAtualizarCompradorComSucesso() {
        Comprador dadosAtualizados = new Comprador();
        dadosAtualizados.setNome("Nome Novo");
        dadosAtualizados.setPais("Argentina");
        dadosAtualizados.setEmail("novo@example.com");

        when(compradorRepository.findById(1L)).thenReturn(Optional.of(existente));
        when(compradorRepository.save(any(Comprador.class))).thenReturn(true);

        boolean resultado = useCase.executar(1L, dadosAtualizados);

        assertTrue(resultado);

        ArgumentCaptor<Comprador> captor = ArgumentCaptor.forClass(Comprador.class);
        verify(compradorRepository).save(captor.capture());

        Comprador salvo = captor.getValue();
        assertEquals(1L, salvo.getCod());
        assertEquals("Nome Novo", salvo.getNome());
        assertEquals("Argentina", salvo.getPais());
        assertEquals("novo@example.com", salvo.getEmail());
    }

    @Test
    void deveLancarExcecaoQuandoCompradorNaoExiste() {
        when(compradorRepository.findById(2L)).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> useCase.executar(2L, new Comprador())
        );

        assertTrue(ex.getMessage().contains("Comprador não encontrado"));
    }

    @Test
    void deveRetornarFalseQuandoSalvamentoFalhar() {
        Comprador dadosAtualizados = new Comprador();
        dadosAtualizados.setNome("Nome Novo");
        dadosAtualizados.setPais("Argentina");
        dadosAtualizados.setEmail("novo@example.com");

        when(compradorRepository.findById(1L)).thenReturn(Optional.of(existente));
        when(compradorRepository.save(any(Comprador.class))).thenReturn(false);

        boolean resultado = useCase.executar(1L, dadosAtualizados);

        assertFalse(resultado);
        // certificar que save foi chamado
        verify(compradorRepository).save(any(Comprador.class));
    }
}
