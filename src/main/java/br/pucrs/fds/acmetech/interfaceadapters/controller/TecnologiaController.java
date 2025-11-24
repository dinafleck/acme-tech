package br.pucrs.fds.acmetech.interfaceadapters.controller;

import br.pucrs.fds.acmetech.application.usecase.BuscarTecnologiaUseCase;
import br.pucrs.fds.acmetech.application.usecase.CadastrarTecnologiaUseCase;
import br.pucrs.fds.acmetech.application.usecase.ListarTecnologiasUseCase;
import br.pucrs.fds.acmetech.domain.model.Tecnologia;
import br.pucrs.fds.acmetech.interfaceadapters.dto.TecnologiaDTO;
import br.pucrs.fds.acmetech.interfaceadapters.mapper.TecnologiaDtoMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tecnologias")
public class TecnologiaController {

    private final CadastrarTecnologiaUseCase cadastrarTecnologiaUseCase;
    private final ListarTecnologiasUseCase listarTecnologiasUseCase;
    private final BuscarTecnologiaUseCase buscarTecnologiaUseCase;

    public TecnologiaController(CadastrarTecnologiaUseCase cadastrarTecnologiaUseCase,
                                ListarTecnologiasUseCase listarTecnologiasUseCase,
                                BuscarTecnologiaUseCase buscarTecnologiaUseCase) {
        this.cadastrarTecnologiaUseCase = cadastrarTecnologiaUseCase;
        this.listarTecnologiasUseCase = listarTecnologiasUseCase;
        this.buscarTecnologiaUseCase = buscarTecnologiaUseCase;
    }

    @PostMapping
    public ResponseEntity<Void> criar(@RequestBody TecnologiaDTO dto) {
        Tecnologia tecnologia = TecnologiaDtoMapper.toDomain(dto);
        cadastrarTecnologiaUseCase.executar(tecnologia, dto.getCodFornecedor());
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<TecnologiaDTO>> listar() {
        List<Tecnologia> tecnologias = listarTecnologiasUseCase.executar();
        List<TecnologiaDTO> dtos = tecnologias.stream()
                .map(TecnologiaDtoMapper::toDto)
                .toList();
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TecnologiaDTO> buscarPorId(@PathVariable Long id) {
        Tecnologia tecnologia = buscarTecnologiaUseCase.executar(id);
        return ResponseEntity.ok(TecnologiaDtoMapper.toDto(tecnologia));
    }
}
