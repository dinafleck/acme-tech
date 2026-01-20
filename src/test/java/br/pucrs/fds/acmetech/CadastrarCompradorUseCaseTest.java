package br.pucrs.fds.acmetech;

import br.pucrs.fds.acmetech.application.usecase.CadastrarCompradorUseCase;
import br.pucrs.fds.acmetech.domain.model.Comprador;
import br.pucrs.fds.acmetech.domain.repository.CompradorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CadastrarCompradorUseCaseTest {

    @Mock
    private CompradorRepository compradorRepository;

    @InjectMocks
    private CadastrarCompradorUseCase useCase;

    private Comprador comprador;

    @BeforeEach
    void setup() {
        comprador = new Comprador();
        comprador.setCod(1L);
        comprador.setNome("Novo Cliente");
        comprador.setPais("Brasil");
        comprador.setEmail("cliente@example.com");
    }

    @Test
    void deveCadastrarQuandoNaoExistir() {
        when(compradorRepository.existsById(1L)).thenReturn(false);
        when(compradorRepository.save(any(Comprador.class))).thenReturn(true);

        boolean resultado = useCase.executar(comprador);

        assertTrue(resultado);
        verify(compradorRepository).save(comprador);
    }

    @Test
    void deveLancarExcecaoQuandoJaExistir() {
        when(compradorRepository.existsById(1L)).thenReturn(true);

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> useCase.executar(comprador)
        );

        assertTrue(ex.getMessage().contains("Já existe comprador"));
        verify(compradorRepository, never()).save(any());
    }

    @Test
    void deveRetornarFalseQuandoSalvarFalhar() {
        when(compradorRepository.existsById(1L)).thenReturn(false);
        when(compradorRepository.save(any(Comprador.class))).thenReturn(false);

        boolean resultado = useCase.executar(comprador);

        assertFalse(resultado);
        verify(compradorRepository).save(comprador);
    }
}
