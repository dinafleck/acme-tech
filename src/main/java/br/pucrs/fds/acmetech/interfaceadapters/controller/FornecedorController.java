package br.pucrs.fds.acmetech.interfaceadapters.controller;

import br.pucrs.fds.acmetech.application.usecase.*;
import br.pucrs.fds.acmetech.interfaceadapters.dto.FornecedorDTO;
import br.pucrs.fds.acmetech.interfaceadapters.mapper.FornecedorDtoMapper;
import br.pucrs.fds.acmetech.domain.model.Fornecedor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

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
        Fornecedor fornecedor = FornecedorDtoMapper.toDomain(dto);
        return ResponseEntity.ok(cadastrarFornecedorUseCase.executar(fornecedor));
    }

    @GetMapping("/{cod}")
    public ResponseEntity<FornecedorDTO> buscar(@PathVariable long cod) {
        Fornecedor fornecedor = buscarFornecedorUseCase.executar(cod);
        return ResponseEntity.ok(FornecedorDtoMapper.toDto(fornecedor));
    }

    @GetMapping
    public ResponseEntity<List<FornecedorDTO>> listarTodos() {
        List<FornecedorDTO> dtos = listarFornecedoresUseCase.executar().stream()
            .map(FornecedorDtoMapper::toDto)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
}
