package br.pucrs.fds.acmetech.interfaceadapters.controller;


import br.pucrs.fds.acmetech.application.usecase.*;
import br.pucrs.fds.acmetech.interfaceadapters.dto.CompradorDTO;
import br.pucrs.fds.acmetech.interfaceadapters.mapper.CompradorDtoMapper;
import br.pucrs.fds.acmetech.domain.model.Comprador;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.stream.Collectors;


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
Comprador comprador = CompradorDtoMapper.toDomain(dto);
return ResponseEntity.ok(cadastrarCompradorUseCase.executar(comprador));
}


@GetMapping("/{cod}")
public ResponseEntity<CompradorDTO> buscar(@PathVariable long cod) {
Comprador comprador = buscarCompradorUseCase.executar(cod);
return ResponseEntity.ok(CompradorDtoMapper.toDto(comprador));
}


@PutMapping
public ResponseEntity<Boolean> atualizar(@RequestBody CompradorDTO dto) {
    Comprador comprador = CompradorDtoMapper.toDomain(dto);
    return ResponseEntity.ok(atualizarCompradorUseCase.executar(dto.getCod(), comprador));
}


@GetMapping
public ResponseEntity<List<CompradorDTO>> listarTodos() {
List<CompradorDTO> dtos = listarCompradoresUseCase.executar().stream()
.map(CompradorDtoMapper::toDto)
.collect(Collectors.toList());
return ResponseEntity.ok(dtos);
}


@GetMapping("/{cod}/compras")
public ResponseEntity<?> listarCompras(@PathVariable long cod) {
return ResponseEntity.ok(listarComprasPorCompradorUseCase.executar(cod));
}
}