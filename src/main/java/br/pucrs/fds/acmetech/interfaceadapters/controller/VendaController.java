package br.pucrs.fds.acmetech.interfaceadapters.controller;

import br.pucrs.fds.acmetech.application.usecase.*;
import br.pucrs.fds.acmetech.domain.model.Venda;
import br.pucrs.fds.acmetech.interfaceadapters.dto.VendaDTO;
import br.pucrs.fds.acmetech.interfaceadapters.mapper.VendaDtoMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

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
        return ResponseEntity.ok(cadastrarVendaUseCase.executar(
            dto.getNum(),
            dto.getCodComprador(),
            dto.getCodTecnologia(),
            dto.getData()
        ));
    }

    @GetMapping("/{num}")
    public ResponseEntity<VendaDTO> buscar(@PathVariable long num) {
        Venda venda = buscarVendaUseCase.executar(num);
        return ResponseEntity.ok(VendaDtoMapper.toDto(venda));
    }

    @GetMapping
    public ResponseEntity<List<VendaDTO>> listarTodos() {
        List<VendaDTO> dtos = listarVendasUseCase.executar().stream()
            .map(VendaDtoMapper::toDto)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @DeleteMapping("/{num}")
public ResponseEntity<Void> remover(@PathVariable long num) {
    removerVendaUseCase.executar(num);
    return ResponseEntity.ok().build();
}

    @GetMapping("/{tecnologiaId}/{compradorId}/valor")
    public ResponseEntity<Double> calcularValor(@PathVariable Long tecnologiaId, @PathVariable Long compradorId) {
        return ResponseEntity.ok(calcularValorFinalVendaUseCase.calcular(tecnologiaId, compradorId));
    }
}
