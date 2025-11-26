package br.pucrs.fds.acmetech;

import br.pucrs.fds.acmetech.application.usecase.RemoverVendaUseCase;
import br.pucrs.fds.acmetech.domain.repository.VendaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RemoverVendaUseCaseTest {

    @Mock
    private VendaRepository vendaRepository;

    @InjectMocks
    private RemoverVendaUseCase useCase;

    @Test
    void deveChamarRemoveLogicamente() {
        useCase.executar(123L);

        verify(vendaRepository).removeLogically(123L);
    }
}
