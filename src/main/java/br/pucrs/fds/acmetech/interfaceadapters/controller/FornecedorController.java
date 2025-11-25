package br.pucrs.fds.acmetech.interfaceadapters.controller;

import br.pucrs.fds.acmetech.application.usecase.*;
import br.pucrs.fds.acmetech.interfaceadapters.dto.FornecedorDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/acmetech/fornecedor")
public class FornecedorController {

    private final CadastrarFornecedorUseCase cadastrarFornecedorUseCase;
    private final BuscarFornecedorUseCase buscarFornecedorUseCase;
    private final ListarFornecedoresUseCase listarFornecedoresUseCase;

    public FornecedorController(CadastrarFornecedorUseCase cadastrar, BuscarFornecedorUseCase buscar,
                                 ListarFornecedoresUseCase listar) {
        this.cadastrarFornecedorUseCase = cadastrar;
        this.buscarFornecedorUseCase = buscar;
        this.listarFornecedoresUseCase = listar;
    }

    @PostMapping
    public ResponseEntity<Boolean> cadastrar(@RequestBody FornecedorDTO dto) {
        return ResponseEntity.ok(cadastrarFornecedorUseCase.executar(dto));
    }

    @GetMapping("/{cod}")
    public ResponseEntity<FornecedorDTO> buscar(@PathVariable long cod) {
        return ResponseEntity.ok(buscarFornecedorUseCase.executar(cod));
    }

    @GetMapping
    public ResponseEntity<List<FornecedorDTO>> listarTodos() {
        return ResponseEntity.ok(listarFornecedoresUseCase.executar());
    }
}
