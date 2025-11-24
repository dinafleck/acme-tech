package br.pucrs.fds.acmetech.application.usecase;

import br.pucrs.fds.acmetech.domain.model.Tecnologia;
import br.pucrs.fds.acmetech.domain.repository.TecnologiaRepository;
import org.springframework.stereotype.Service;

@Service
public class BuscarTecnologiaUseCase {

    private final TecnologiaRepository tecnologiaRepository;

    public BuscarTecnologiaUseCase(TecnologiaRepository tecnologiaRepository) {
        this.tecnologiaRepository = tecnologiaRepository;
    }

    public Tecnologia executar(Long id) {
        return tecnologiaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tecnologia não encontrada: " + id));
    }
}
