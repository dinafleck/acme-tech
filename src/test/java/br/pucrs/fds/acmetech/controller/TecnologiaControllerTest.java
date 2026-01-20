package br.pucrs.fds.acmetech.controller;

import br.pucrs.fds.acmetech.application.usecase.BuscarTecnologiaUseCase;
import br.pucrs.fds.acmetech.application.usecase.CadastrarTecnologiaUseCase;
import br.pucrs.fds.acmetech.application.usecase.ListarTecnologiasUseCase;
import br.pucrs.fds.acmetech.domain.model.Tecnologia;
import br.pucrs.fds.acmetech.interfaceadapters.controller.TecnologiaController;
import br.pucrs.fds.acmetech.interfaceadapters.dto.TecnologiaDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TecnologiaControllerTest {

    @Mock
    private CadastrarTecnologiaUseCase cadastrar;
    @Mock
    private ListarTecnologiasUseCase listar;
    @Mock
    private BuscarTecnologiaUseCase buscar;

    private TecnologiaController controller;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        controller = new TecnologiaController(cadastrar, listar, buscar);
    }

    @SuppressWarnings("deprecation")
    @Test
    void criar_delegatesToUseCase_and_returnsOk() {
        TecnologiaDTO dto = new TecnologiaDTO();
        dto.setId(1L);
        dto.setCodFornecedor(5L);

        // no return expected from cadastrar, only ok response
        var resp = controller.criar(dto);

        assertEquals(200, resp.getStatusCodeValue());
        verify(cadastrar).executar(any(Tecnologia.class), eq(5L));
    }

    @Test
    void listar_returnsDtos() {
        Tecnologia t = new Tecnologia(1L, "M", "D", 10.0, 0,0, null);
        when(listar.executar()).thenReturn(List.of(t));

        var resp = controller.listar();

        assertEquals(1, resp.getBody().size());
    }

    @Test
    void buscarPorId_returnsDto() {
        Tecnologia t = new Tecnologia(2L, "X", "Y", 20.0,0,0, null);
        when(buscar.executar(2L)).thenReturn(t);

        var resp = controller.buscarPorId(2L);

        assertEquals(2L, resp.getBody().getId());
    }
}
