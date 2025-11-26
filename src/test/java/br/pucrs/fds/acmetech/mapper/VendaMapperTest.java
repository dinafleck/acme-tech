package br.pucrs.fds.acmetech.mapper;

import br.pucrs.fds.acmetech.domain.model.Venda;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.CompradorEntity;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.FornecedorEntity;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.TecnologiaEntity;
import br.pucrs.fds.acmetech.infrastructure.persistence.entity.VendaEntity;
import br.pucrs.fds.acmetech.interfaceadapters.mapper.VendaMapper;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class VendaMapperTest {

    @Test
    void toDomain_and_toEntity_withNestedObjects() {
        CompradorEntity cEnt = CompradorEntity.builder()
                .cod(21L).nome("C").pais("BR").email("a@a.com").build();

        FornecedorEntity fEnt = FornecedorEntity.builder()
                .cod(31L).nome("F").dataFundacao(LocalDate.now()).build();

        TecnologiaEntity tEnt = TecnologiaEntity.builder()
                .id(41L).modelo("T").descricao("D").valorBase(50.0).fornecedor(fEnt).build();

        VendaEntity vEnt = VendaEntity.builder()
                .num(100L)
                .data(LocalDate.of(2025,1,1))
                .valorFinal(999.0)
                .removida(false)
                .comprador(cEnt)
                .tecnologia(tEnt)
                .build();

        Venda domain = VendaMapper.toDomain(vEnt);

        assertNotNull(domain);
        assertEquals(100L, domain.getNum());
        assertEquals(999.0, domain.getValorFinal());
        assertFalse(domain.isRemovida());
        assertNotNull(domain.getComprador());
        assertNotNull(domain.getTecnologia());

        VendaEntity e2 = VendaMapper.toEntity(domain);
        assertNotNull(e2);
        assertEquals(vEnt.getNum(), e2.getNum());
        assertNotNull(e2.getComprador());
        assertNotNull(e2.getTecnologia());
    }

    @Test
    void mapsNullToNull() {
        assertNull(VendaMapper.toDomain(null));
        assertNull(VendaMapper.toEntity(null));
    }
}
