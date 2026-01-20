package br.pucrs.fds.acmetech;

import br.pucrs.fds.acmetech.application.usecase.CadastrarFornecedorUseCase;
import br.pucrs.fds.acmetech.domain.model.Fornecedor;
import br.pucrs.fds.acmetech.domain.repository.FornecedorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CadastrarFornecedorUseCaseTest {

    @Mock
    private FornecedorRepository fornecedorRepository;

    @InjectMocks
    private CadastrarFornecedorUseCase useCase;

    private Fornecedor fornecedor;

    @BeforeEach
    void setup() {
        fornecedor = new Fornecedor(1L, "Forn", LocalDate.now(), null);
    }

    @Test
    void deveCadastrarQuandoNaoExistir() {
        when(fornecedorRepository.existsById(1L)).thenReturn(false);
        when(fornecedorRepository.save(any(Fornecedor.class))).thenReturn(true);

        boolean r = useCase.executar(fornecedor);

        assertTrue(r);
        verify(fornecedorRepository).save(fornecedor);
    }

    @Test
    void deveLancarExcecaoQuandoJaExistir() {
        when(fornecedorRepository.existsById(1L)).thenReturn(true);

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> useCase.executar(fornecedor)
        );

        assertTrue(ex.getMessage().contains("Já existe fornecedor"));
        verify(fornecedorRepository, never()).save(any());
    }

    @Test
    void deveRetornarFalseQuandoSalvarFalhar() {
        when(fornecedorRepository.existsById(1L)).thenReturn(false);
        when(fornecedorRepository.save(any(Fornecedor.class))).thenReturn(false);

        boolean r = useCase.executar(fornecedor);

        assertFalse(r);
        verify(fornecedorRepository).save(fornecedor);
    }
}
