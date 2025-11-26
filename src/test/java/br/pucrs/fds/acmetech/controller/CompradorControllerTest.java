package br.pucrs.fds.acmetech.controller;

import br.pucrs.fds.acmetech.application.usecase.*;
import br.pucrs.fds.acmetech.domain.model.Comprador;
import br.pucrs.fds.acmetech.domain.model.Venda;
import br.pucrs.fds.acmetech.interfaceadapters.controller.CompradorController;
import br.pucrs.fds.acmetech.interfaceadapters.dto.CompradorDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CompradorControllerTest {

    @Mock
    private CadastrarCompradorUseCase cadastrar;
    @Mock
    private BuscarCompradorUseCase buscar;
    @Mock
    private AtualizarCompradorUseCase atualizar;
    @Mock
    private ListarCompradoresUseCase listar;
    @Mock
    private ListarComprasPorCompradorUseCase listarCompras;

    private CompradorController controller;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        controller = new CompradorController(cadastrar, buscar, atualizar, listar, listarCompras);
    }

    @Test
    void cadastrar_delegaParaUseCase() {
        CompradorDTO dto = new CompradorDTO();
        dto.setCod(1L);
        dto.setNome("N");
        dto.setPais("BR");
        dto.setEmail("a@a.com");

        when(cadastrar.executar(any(Comprador.class))).thenReturn(true);

        var resp = controller.cadastrar(dto);

        assertTrue(resp.getBody());
        verify(cadastrar).executar(any(Comprador.class));
    }

    @Test
    void buscar_retornaDto() {
        Comprador c = new Comprador(2L, "C2", "BR", "b@b.com");
        when(buscar.executar(2L)).thenReturn(c);

        var resp = controller.buscar(2L);

        assertEquals(2L, resp.getBody().getCod());
    }

    @Test
    void atualizar_delega() {
        CompradorDTO dto = new CompradorDTO();
        dto.setCod(3L);
        dto.setNome("X");
        when(atualizar.executar(eq(3L), any(Comprador.class))).thenReturn(true);

        var resp = controller.atualizar(dto);

        assertTrue(resp.getBody());
        verify(atualizar).executar(eq(3L), any(Comprador.class));
    }

    @Test
    void listarTodos_returnsDtos() {
        var c1 = new Comprador(1L, "A", "BR", "a@a.com");
        var c2 = new Comprador(2L, "B", "BR", "b@b.com");
        when(listar.executar()).thenReturn(List.of(c1, c2));

        var resp = controller.listarTodos();

        assertEquals(2, resp.getBody().size());
    }

    @Test
    void listarCompras_delega() {
        Venda v = new Venda(10L, LocalDate.now(), 1.0, new Comprador(), null, false);
        when(listarCompras.executar(1L)).thenReturn(List.of(v));

        var resp = controller.listarCompras(1L);

        assertNotNull(resp.getBody());
        verify(listarCompras).executar(1L);
    }
}
