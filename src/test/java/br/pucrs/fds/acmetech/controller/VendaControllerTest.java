package br.pucrs.fds.acmetech.controller;

import br.pucrs.fds.acmetech.application.usecase.*;
import br.pucrs.fds.acmetech.domain.model.Venda;
import br.pucrs.fds.acmetech.interfaceadapters.controller.VendaController;
import br.pucrs.fds.acmetech.interfaceadapters.dto.VendaDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class VendaControllerTest {

    @Mock
    private CadastrarVendaUseCase cadastrar;
    @Mock
    private BuscarVendaUseCase buscar;
    @Mock
    private ListarVendasUseCase listar;
    @Mock
    private RemoverVendaUseCase remover;
    @Mock
    private CalcularValorFinalVendaUseCase calcular;

    private VendaController controller;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        controller = new VendaController(cadastrar, buscar, listar, remover, calcular);
    }

    @Test
    void cadastrar_callsUseCase() {
        VendaDTO dto = new VendaDTO();
        dto.setNum(1L);
        dto.setCodComprador(2L);
        dto.setTecnologiaId(3L);
        dto.setData(LocalDate.now());

        when(cadastrar.executar(1L, 2L, 3L, dto.getData())).thenReturn(true);

        var resp = controller.cadastrar(dto);

        assertTrue(resp.getBody());
        verify(cadastrar).executar(1L, 2L, 3L, dto.getData());
    }

    @Test
    void buscar_returnsDto() {
        Venda v = new Venda(9L, LocalDate.now(), 50.0, null, null, false);
        when(buscar.executar(9L)).thenReturn(v);

        var resp = controller.buscar(9L);

        assertEquals(9L, resp.getBody().getNum());
    }

    @Test
    void listar_returnsDtos() {
        Venda v = new Venda(9L, LocalDate.now(), 50.0, null, null, false);
        when(listar.executar()).thenReturn(List.of(v));

        var resp = controller.listarTodos();

        assertEquals(1, resp.getBody().size());
    }

    @Test
    void remover_callsUseCase() {
        var resp = controller.remover(11L);

        assertEquals(200, resp.getStatusCodeValue());
        verify(remover).executar(11L);
    }

    @Test
    void calcularValor_delegates() {
        when(calcular.calcular(5L, 6L)).thenReturn(123.0);

        var resp = controller.calcularValor(5L, 6L);

        assertEquals(123.0, resp.getBody());
    }
}
