package br.pucrs.fds.acmetech.application.usecase;
import br.pucrs.fds.acmetech.domain.repository.VendaRepository;
import org.springframework.stereotype.Service;

@Service
public class RemoverVendaUseCase {

    private final VendaRepository vendaRepository;

    public RemoverVendaUseCase(VendaRepository vendaRepository) {
        this.vendaRepository = vendaRepository;
    }

    public void executar(Long num) {
        vendaRepository.removeLogically(num);
    }
}
