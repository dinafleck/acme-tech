package br.pucrs.fds.acmetech.interfaceadapters.controller;

import br.pucrs.fds.acmetech.application.usecase.*;
import br.pucrs.fds.acmetech.interfaceadapters.dto.VendaDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/acmetech/venda")
public class VendaController {

    private final CadastrarVendaUseCase cadastrarVendaUseCase;
    private final BuscarVendaUseCase buscarVendaUseCase;
    private final ListarVendasUseCase listarVendasUseCase;
    private final RemoverVendaUseCase removerVendaUseCase;
    private final CalcularValorFinalVendaUseCase calcularValorFinalVendaUseCase;

    public VendaController(CadastrarVendaUseCase cadastrar, BuscarVendaUseCase buscar, ListarVendasUseCase listar,
                           RemoverVendaUseCase remover, CalcularValorFinalVendaUseCase calcular) {
        this.cadastrarVendaUseCase = cadastrar;
        this.buscarVendaUseCase = buscar;
        this.listarVendasUseCase = listar;
        this.removerVendaUseCase = remover;
        this.calcularValorFinalVendaUseCase = calcular;
    }

    @PostMapping
    public ResponseEntity<Boolean> cadastrar(@RequestBody VendaDTO dto) {
        return ResponseEntity.ok(cadastrarVendaUseCase.executar(dto));
    }

    @GetMapping("/{num}")
    public ResponseEntity<VendaDTO> buscar(@PathVariable long num) {
        return ResponseEntity.ok(buscarVendaUseCase.executar(num));
    }

    @GetMapping
    public ResponseEntity<List<VendaDTO>> listarTodos() {
        return ResponseEntity.ok(listarVendasUseCase.executar());
    }

    @DeleteMapping("/{num}")
    public ResponseEntity<Boolean> remover(@PathVariable long num) {
        return ResponseEntity.ok(removerVendaUseCase.executar(num));
    }

    @GetMapping("/{num}/valor")
    public ResponseEntity<Double> calcularValor(@PathVariable long num) {
        return ResponseEntity.ok(calcularValorFinalVendaUseCase.executar(num));
    }
}
