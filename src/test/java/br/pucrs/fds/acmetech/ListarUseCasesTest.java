package br.pucrs.fds.acmetech;

import br.pucrs.fds.acmetech.application.usecase.*;
import br.pucrs.fds.acmetech.domain.model.Comprador;
import br.pucrs.fds.acmetech.domain.model.Fornecedor;
import br.pucrs.fds.acmetech.domain.model.Tecnologia;
import br.pucrs.fds.acmetech.domain.model.Venda;
import br.pucrs.fds.acmetech.domain.repository.CompradorRepository;
import br.pucrs.fds.acmetech.domain.repository.FornecedorRepository;
import br.pucrs.fds.acmetech.domain.repository.TecnologiaRepository;
import br.pucrs.fds.acmetech.domain.repository.VendaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ListarUseCasesTest {

    @Mock
    private CompradorRepository compradorRepository;

    @Mock
    private FornecedorRepository fornecedorRepository;

    @Mock
    private TecnologiaRepository tecnologiaRepository;

    @Mock
    private VendaRepository vendaRepository;

    @InjectMocks
    private ListarCompradoresUseCase listarCompradores;

    @InjectMocks
    private ListarFornecedoresUseCase listarFornecedores;

    @InjectMocks
    private ListarTecnologiasUseCase listarTecnologias;

    @InjectMocks
    private ListarVendasUseCase listarVendas;

    @InjectMocks
    private ListarComprasPorCompradorUseCase listarComprasPorComprador;

    private Comprador c1, c2;
    private Fornecedor f1;
    private Tecnologia t1;
    private Venda v1, v2, vRemovida;

    @BeforeEach
    void setup() {
        c1 = new Comprador(1L, "C1", "BR", "a@a.com");
        c2 = new Comprador(2L, "C2", "US", "b@b.com");

        f1 = new Fornecedor(1L, "F1", LocalDate.now(), null);

        t1 = new Tecnologia(10L, "M", "D", 100.0, 0, 0, f1);

        v1 = new Venda(1L, LocalDate.now(), 100.0, c1, t1, false);
        v2 = new Venda(2L, LocalDate.now(), 200.0, c2, t1, false);
        vRemovida = new Venda(3L, LocalDate.now(), 50.0, c1, t1, true);
    }

    @Test
    void deveListarCompradores() {
        when(compradorRepository.findAll()).thenReturn(List.of(c1, c2));

        var result = listarCompradores.executar();

        assertEquals(2, result.size());
        assertTrue(result.contains(c1));
    }

    @Test
    void deveListarFornecedores() {
        when(fornecedorRepository.findAll()).thenReturn(List.of(f1));

        var result = listarFornecedores.executar();

        assertEquals(1, result.size());
        assertEquals(f1, result.get(0));
    }

    @Test
    void deveListarTecnologias() {
        when(tecnologiaRepository.findAll()).thenReturn(List.of(t1));

        var result = listarTecnologias.executar();

        assertEquals(1, result.size());
        assertEquals(t1, result.get(0));
    }

    @Test
    void deveListarComprasPorComprador() {
        when(vendaRepository.findByComprador(1L)).thenReturn(List.of(v1, vRemovida));

        var result = listarComprasPorComprador.executar(1L);

        assertEquals(2, result.size());
        assertTrue(result.contains(v1));
        assertTrue(result.contains(vRemovida));
    }

    @Test
    void deveListarVendasSemRemovidas() {
        when(vendaRepository.findAll()).thenReturn(List.of(v1, v2, vRemovida));

        var result = listarVendas.executar();

        assertEquals(2, result.size());
        assertFalse(result.stream().anyMatch(Venda::isRemovida));
    }
}
