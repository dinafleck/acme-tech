package br.pucrs.fds.acmetech.interfaceadapters.controller;

import br.pucrs.fds.acmetech.application.usecase.*;
import br.pucrs.fds.acmetech.interfaceadapters.dto.CompradorDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/acmetech/comprador")
public class CompradorController {

    private final CadastrarCompradorUseCase cadastrarCompradorUseCase;
    private final BuscarCompradorUseCase buscarCompradorUseCase;
    private final AtualizarCompradorUseCase atualizarCompradorUseCase;
    private final ListarCompradoresUseCase listarCompradoresUseCase;
    private final ListarComprasPorCompradorUseCase listarComprasPorCompradorUseCase;

    public CompradorController(CadastrarCompradorUseCase cadastrar, BuscarCompradorUseCase buscar,
                                AtualizarCompradorUseCase atualizar, ListarCompradoresUseCase listar,
                                ListarComprasPorCompradorUseCase compras) {
        this.cadastrarCompradorUseCase = cadastrar;
        this.buscarCompradorUseCase = buscar;
        this.atualizarCompradorUseCase = atualizar;
        this.listarCompradoresUseCase = listar;
        this.listarComprasPorCompradorUseCase = compras;
    }

    @PostMapping
    public ResponseEntity<Boolean> cadastrar(@RequestBody CompradorDTO dto) {
        return ResponseEntity.ok(cadastrarCompradorUseCase.executar(dto));
    }

    @GetMapping("/{cod}")
    public ResponseEntity<CompradorDTO> buscar(@PathVariable long cod) {
        return ResponseEntity.ok(buscarCompradorUseCase.executar(cod));
    }

    @PutMapping
    public ResponseEntity<Boolean> atualizar(@RequestBody CompradorDTO dto) {
        return ResponseEntity.ok(atualizarCompradorUseCase.executar(dto));
    }

    @GetMapping
    public ResponseEntity<List<CompradorDTO>> listarTodos() {
        return ResponseEntity.ok(listarCompradoresUseCase.executar());
    }

    @GetMapping("/{cod}/compras")
    public ResponseEntity<?> listarCompras(@PathVariable long cod) {
        return ResponseEntity.ok(listarComprasPorCompradorUseCase.executar(cod));
    }
}
