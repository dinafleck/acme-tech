package br.pucrs.fds.acmetech.application.usecase;

import br.pucrs.fds.acmetech.domain.model.Tecnologia;
import br.pucrs.fds.acmetech.domain.repository.TecnologiaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListarTecnologiasUseCase {

    private final TecnologiaRepository tecnologiaRepository;

    public ListarTecnologiasUseCase(TecnologiaRepository tecnologiaRepository) {
        this.tecnologiaRepository = tecnologiaRepository;
    }

    public List<Tecnologia> executar() {
        return tecnologiaRepository.findAll();
    }
}
