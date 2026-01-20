package br.pucrs.fds.acmetech;

import br.pucrs.fds.acmetech.application.usecase.CalcularValorFinalVendaUseCase;
import br.pucrs.fds.acmetech.domain.enums.Area;
import br.pucrs.fds.acmetech.domain.model.Comprador;
import br.pucrs.fds.acmetech.domain.model.Fornecedor;
import br.pucrs.fds.acmetech.domain.model.Tecnologia;
import br.pucrs.fds.acmetech.domain.model.Venda;
import br.pucrs.fds.acmetech.domain.repository.TecnologiaRepository;
import br.pucrs.fds.acmetech.domain.repository.VendaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CalcularValorFinalVendaUseCaseTest {

    @Mock
    private TecnologiaRepository tecnologiaRepository;

    @Mock
    private VendaRepository vendaRepository;

    @InjectMocks
    private CalcularValorFinalVendaUseCase useCase;

    private Tecnologia tecnologia;
    private Fornecedor fornecedor;

    @BeforeEach
    void setup() {
        fornecedor = new Fornecedor();
        //fornecedor.setId(1L);

        tecnologia = new Tecnologia();
        tecnologia.setId(10L);
        //tecnologia.setNome("Tech X");
        tecnologia.setValorBase(100.0);
        tecnologia.setFornecedor(fornecedor);
    }

    @Test
    void deveCalcularValorFinalAreaTI_SemDesconto() {
        fornecedor.setArea(Area.TI); // +20%

        when(tecnologiaRepository.findById(10L))
                .thenReturn(Optional.of(tecnologia));

        when(vendaRepository.findByComprador(1L))
                .thenReturn(Collections.emptyList());

        double valor = useCase.calcular(10L, 1L);

        assertEquals(120.0, valor, 0.0001);
    }

    @Test
    void deveCalcularValorFinalAreaAndroides_SemDesconto() {
        fornecedor.setArea(Area.ANDROIDES); // +15%

        when(tecnologiaRepository.findById(10L)).thenReturn(Optional.of(tecnologia));
        when(vendaRepository.findByComprador(1L)).thenReturn(Collections.emptyList());

        double valor = useCase.calcular(10L, 1L);

        assertEquals(115.0, valor, 0.0001);
    }

    @Test
    void deveCalcularValorFinalAreaEmergente_SemDesconto() {
        fornecedor.setArea(Area.EMERGENTE); // +25%

        when(tecnologiaRepository.findById(10L)).thenReturn(Optional.of(tecnologia));
        when(vendaRepository.findByComprador(1L)).thenReturn(Collections.emptyList());

        double valor = useCase.calcular(10L, 1L);

        assertEquals(125.0, valor, 0.0001);
    }

    @Test
    void deveCalcularValorFinalAreaAlimentos_SemDesconto() {
        fornecedor.setArea(Area.ALIMENTOS); // +10%

        when(tecnologiaRepository.findById(10L)).thenReturn(Optional.of(tecnologia));
        when(vendaRepository.findByComprador(1L)).thenReturn(Collections.emptyList());

        double valor = useCase.calcular(10L, 1L);

        assertEquals(110.0, valor, 0.0001);
    }

    @Test
    void deveAplicarDescontoCumulativo_5Compras() {
        fornecedor.setArea(Area.TI); // +20%

        when(tecnologiaRepository.findById(10L)).thenReturn(Optional.of(tecnologia));

        // 5 compras anteriores
        var vendas = List.of(
                vendaValida(), vendaValida(), vendaValida(), vendaValida(), vendaValida()
        );

        when(vendaRepository.findByComprador(1L)).thenReturn(vendas);

        double valor = useCase.calcular(10L, 1L);

        double esperado = 100.0 * 1.20 * 0.95; // 5% de desconto

        assertEquals(esperado, valor, 0.0001);
    }

    @Test
    void deveAplicarDescontoMaximo_10PorCento() {
        fornecedor.setArea(Area.TI); // +20%

        when(tecnologiaRepository.findById(10L)).thenReturn(Optional.of(tecnologia));

        // 20 compras → deveria limitar a 10%
        var muitasVendas = Collections.nCopies(20, vendaValida());

        when(vendaRepository.findByComprador(1L)).thenReturn(muitasVendas);

        double valor = useCase.calcular(10L, 1L);

        double esperado = 100.0 * 1.20 * 0.90; // limite de 10%

        assertEquals(esperado, valor, 0.0001);
    }

    @Test
    void deveIgnorarVendasRemovidas() {
        fornecedor.setArea(Area.TI);

        when(tecnologiaRepository.findById(10L))
                .thenReturn(Optional.of(tecnologia));

        Venda ativa1 = vendaValida();
        Venda ativa2 = vendaValida();
        Venda removida = vendaRemovida();

        when(vendaRepository.findByComprador(1L))
                .thenReturn(List.of(ativa1, ativa2, removida)); // só 2 válidas

        double valor = useCase.calcular(10L, 1L);

        double esperado = 100 * 1.20 * 0.98; // 2% de desconto

        assertEquals(esperado, valor, 0.0001);
    }

    @Test
    void deveLancarExcecaoQuandoTecnologiaNaoExiste() {
        when(tecnologiaRepository.findById(10L))
                .thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> useCase.calcular(10L, 1L)
        );

        assertTrue(ex.getMessage().contains("Tecnologia não encontrada"));
    }

    // ---------------------
    // Helpers
    // ---------------------
    private Venda vendaValida() {
        Venda v = new Venda();
        v.setRemovida(false);
        v.setComprador(new Comprador());
        return v;
    }

    private Venda vendaRemovida() {
        Venda v = new Venda();
        v.setRemovida(true);
        v.setComprador(new Comprador());
        return v;
    }
}
