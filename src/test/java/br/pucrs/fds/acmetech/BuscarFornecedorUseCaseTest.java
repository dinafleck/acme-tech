package br.pucrs.fds.acmetech;

import br.pucrs.fds.acmetech.application.usecase.BuscarFornecedorUseCase;
import br.pucrs.fds.acmetech.domain.model.Fornecedor;
import br.pucrs.fds.acmetech.domain.repository.FornecedorRepository;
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
class BuscarFornecedorUseCaseTest {

    @Mock
    private FornecedorRepository fornecedorRepository;

    @InjectMocks
    private BuscarFornecedorUseCase useCase;

    private Fornecedor fornecedor;

    @BeforeEach
    void setup() {
        fornecedor = new Fornecedor(1L, "Forn", LocalDate.of(2020,1,1), null);
    }

    @Test
    void deveRetornarFornecedorQuandoExistir() {
        when(fornecedorRepository.findById(1L)).thenReturn(Optional.of(fornecedor));

        Fornecedor f = useCase.executar(1L);

        assertNotNull(f);
        assertEquals(fornecedor, f);
    }

    @Test
    void deveLancarExcecaoQuandoNaoExistir() {
        when(fornecedorRepository.findById(2L)).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> useCase.executar(2L)
        );

        assertTrue(ex.getMessage().contains("Fornecedor não encontrado"));
    }
}
