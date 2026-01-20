package br.pucrs.fds.acmetech.controller;

import br.pucrs.fds.acmetech.application.usecase.CadastrarFornecedorUseCase;
import br.pucrs.fds.acmetech.application.usecase.BuscarFornecedorUseCase;
import br.pucrs.fds.acmetech.application.usecase.ListarFornecedoresUseCase;
import br.pucrs.fds.acmetech.domain.model.Fornecedor;
import br.pucrs.fds.acmetech.interfaceadapters.controller.FornecedorController;
import br.pucrs.fds.acmetech.interfaceadapters.dto.FornecedorDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FornecedorControllerTest {

    @Mock
    private CadastrarFornecedorUseCase cadastrar;
    @Mock
    private BuscarFornecedorUseCase buscar;
    @Mock
    private ListarFornecedoresUseCase listar;

    private FornecedorController controller;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        controller = new FornecedorController(cadastrar, buscar, listar);
    }

    @Test
    void cadastrar_delega() {
        FornecedorDTO dto = new FornecedorDTO();
        dto.setCod(1L);
        dto.setNome("F");
        dto.setDataFundacao(LocalDate.now());

        when(cadastrar.executar(any(Fornecedor.class))).thenReturn(true);

        var resp = controller.cadastrar(dto);

        assertTrue(resp.getBody());
        verify(cadastrar).executar(any(Fornecedor.class));
    }

    @Test
    void buscar_devolveDto() {
        Fornecedor f = new Fornecedor(2L, "F2", LocalDate.now(), null);
        when(buscar.executar(2L)).thenReturn(f);

        var resp = controller.buscar(2L);

        assertEquals(2L, resp.getBody().getCod());
    }

    @Test
    void listar_devolveDtos() {
        Fornecedor f = new Fornecedor(3L, "F3", LocalDate.now(), null);
        when(listar.executar()).thenReturn(List.of(f));

        var resp = controller.listarTodos();

        assertEquals(1, resp.getBody().size());
    }
}
