package br.pucrs.fds.acmetech;

import br.pucrs.fds.acmetech.application.usecase.CadastrarVendaUseCase;
import br.pucrs.fds.acmetech.application.usecase.CalcularValorFinalVendaUseCase;
import br.pucrs.fds.acmetech.domain.model.Comprador;
import br.pucrs.fds.acmetech.domain.model.Tecnologia;
import br.pucrs.fds.acmetech.domain.model.Venda;
import br.pucrs.fds.acmetech.domain.repository.CompradorRepository;
import br.pucrs.fds.acmetech.domain.repository.TecnologiaRepository;
import br.pucrs.fds.acmetech.domain.repository.VendaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CadastrarVendaUseCaseTest {

    @Mock
    private CompradorRepository compradorRepository;

    @Mock
    private TecnologiaRepository tecnologiaRepository;

    @Mock
    private VendaRepository vendaRepository;

    @Mock
    private CalcularValorFinalVendaUseCase calcularValorFinalVendaUseCase;

    @InjectMocks
    private CadastrarVendaUseCase cadastrarVendaUseCase;

    private Comprador comprador;
    private Tecnologia tecnologia;

    @BeforeEach
    void setup() {
        comprador = new Comprador();
        comprador.setCod(1L);
        comprador.setNome("Cliente Teste");

        tecnologia = new Tecnologia();
        tecnologia.setId(10L);
        tecnologia.setValorBase(100.0);
    }

    @Test
    void deveCadastrarVendaComSucesso() {
        Long numVenda = 999L;
        Long codComprador = 1L;
        Long tecnologiaId = 10L;
        LocalDate dataVenda = LocalDate.of(2025, 1, 1);

        when(compradorRepository.findById(codComprador)).thenReturn(Optional.of(comprador));
        when(tecnologiaRepository.findById(tecnologiaId)).thenReturn(Optional.of(tecnologia));
        when(calcularValorFinalVendaUseCase.calcular(tecnologiaId, codComprador)).thenReturn(150.0);
        when(vendaRepository.save(any(Venda.class))).thenReturn(true);

        boolean resultado = cadastrarVendaUseCase.executar(
                numVenda, codComprador, tecnologiaId, dataVenda
        );

        assertTrue(resultado);

        // Capturar o objeto Venda salvo
        ArgumentCaptor<Venda> captor = ArgumentCaptor.forClass(Venda.class);
        verify(vendaRepository).save(captor.capture());
        Venda vendaSalva = captor.getValue();

        assertEquals(numVenda, vendaSalva.getNum());
        assertEquals(comprador, vendaSalva.getComprador());
        assertEquals(tecnologia, vendaSalva.getTecnologia());
        assertEquals(150.0, vendaSalva.getValorFinal());
        assertEquals(dataVenda, vendaSalva.getData());
        assertFalse(vendaSalva.isRemovida());
    }

    @Test
    void deveUsarDataAtualQuandoDataVendaForNull() {
        Long numVenda = 500L;

        when(compradorRepository.findById(1L)).thenReturn(Optional.of(comprador));
        when(tecnologiaRepository.findById(10L)).thenReturn(Optional.of(tecnologia));
        when(calcularValorFinalVendaUseCase.calcular(10L, 1L)).thenReturn(120.0);
        when(vendaRepository.save(any(Venda.class))).thenReturn(true);

        cadastrarVendaUseCase.executar(numVenda, 1L, 10L, null);

        ArgumentCaptor<Venda> captor = ArgumentCaptor.forClass(Venda.class);
        verify(vendaRepository).save(captor.capture());
        Venda venda = captor.getValue();

        assertEquals(LocalDate.now(), venda.getData());
    }

    @Test
    void deveLancarExcecaoQuandoCompradorNaoExiste() {
        when(compradorRepository.findById(1L)).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> cadastrarVendaUseCase.executar(1L, 1L, 10L, LocalDate.now())
        );

        assertTrue(ex.getMessage().contains("Comprador não encontrado"));
    }

    @Test
    void deveLancarExcecaoQuandoTecnologiaNaoExiste() {
        when(compradorRepository.findById(1L)).thenReturn(Optional.of(comprador));
        when(tecnologiaRepository.findById(10L)).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> cadastrarVendaUseCase.executar(1L, 1L, 10L, LocalDate.now())
        );

        assertTrue(ex.getMessage().contains("Tecnologia não encontrada"));
    }
}
