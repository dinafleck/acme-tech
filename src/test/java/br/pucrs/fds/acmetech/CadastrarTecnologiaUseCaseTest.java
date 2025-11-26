package br.pucrs.fds.acmetech;

import br.pucrs.fds.acmetech.application.usecase.CadastrarTecnologiaUseCase;
import br.pucrs.fds.acmetech.domain.model.Fornecedor;
import br.pucrs.fds.acmetech.domain.model.Tecnologia;
import br.pucrs.fds.acmetech.domain.repository.FornecedorRepository;
import br.pucrs.fds.acmetech.domain.repository.TecnologiaRepository;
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
class CadastrarTecnologiaUseCaseTest {

    @Mock
    private TecnologiaRepository tecnologiaRepository;

    @Mock
    private FornecedorRepository fornecedorRepository;

    @InjectMocks
    private CadastrarTecnologiaUseCase useCase;

    private Fornecedor fornecedor;
    private Tecnologia tecnologia;

    @BeforeEach
    void setup() {
        fornecedor = new Fornecedor(5L, "F", LocalDate.now(), null);
        tecnologia = new Tecnologia();
        tecnologia.setId(10L);
        tecnologia.setValorBase(200.0);
    }

    @Test
    void deveCadastrarQuandoTudoOK() {
        when(fornecedorRepository.findById(5L)).thenReturn(Optional.of(fornecedor));
        when(tecnologiaRepository.existsById(10L)).thenReturn(false);
        when(tecnologiaRepository.save(any(Tecnologia.class))).thenReturn(true);

        boolean r = useCase.executar(tecnologia, 5L);

        assertTrue(r);
        assertEquals(fornecedor, tecnologia.getFornecedor());
        verify(tecnologiaRepository).save(tecnologia);
    }

    @Test
    void deveLancarExcecaoQuandoFornecedorNaoExistir() {
        when(fornecedorRepository.findById(5L)).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> useCase.executar(tecnologia, 5L)
        );

        assertTrue(ex.getMessage().contains("Fornecedor não encontrado"));
        verify(tecnologiaRepository, never()).save(any());
    }

    @Test
    void deveLancarExcecaoQuandoTecnologiaExistir() {
        when(fornecedorRepository.findById(5L)).thenReturn(Optional.of(fornecedor));
        when(tecnologiaRepository.existsById(10L)).thenReturn(true);

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> useCase.executar(tecnologia, 5L)
        );

        assertTrue(ex.getMessage().contains("Já existe tecnologia"));
        verify(tecnologiaRepository, never()).save(any());
    }

    @Test
    void deveRetornarFalseQuandoSalvarFalhar() {
        when(fornecedorRepository.findById(5L)).thenReturn(Optional.of(fornecedor));
        when(tecnologiaRepository.existsById(10L)).thenReturn(false);
        when(tecnologiaRepository.save(any(Tecnologia.class))).thenReturn(false);

        boolean r = useCase.executar(tecnologia, 5L);

        assertFalse(r);
        verify(tecnologiaRepository).save(tecnologia);
    }
}
