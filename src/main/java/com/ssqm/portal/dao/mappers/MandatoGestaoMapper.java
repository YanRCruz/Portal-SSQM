package com.ssqm.portal.dao.mappers;

import java.time.LocalDate;

import com.ssqm.portal.model.entities.MandatoGestao;
import com.ssqm.portal.model.enums.EscopoGestao;
import com.ssqm.portal.model.enums.FuncaoGestao;
import com.ssqm.portal.model.valueobjects.UnidadeReferencia;

public class MandatoGestaoMapper implements CsvMapper<MandatoGestao> {

    public static final String[] CABECALHO = {
        "ID", "SERVIDOR_ID", "ESCOPO", "UNIDADE_ID", "FUNCAO",
        "PORTARIA_NOMEACAO", "DATA_INICIO", "DATA_FIM", "DATA_ENCERRAMENTO"
    };

    @Override
    public String[] paraColunas(MandatoGestao mandato) {
        String dataEncerramento = "";
        if (mandato.getDataEncerramento().isPresent()) {
            dataEncerramento = mandato.getDataEncerramento().get().toString();
        }

        return new String[] {
            mandato.getId(),
            mandato.getServidorId(),
            mandato.getUnidade().escopo().name(),
            mandato.getUnidade().unidadeId(),
            mandato.getFuncao().name(),
            mandato.getPortariaNomeacao(),
            mandato.getDataInicio().toString(),
            mandato.getDataFim().toString(),
            dataEncerramento
        };
    }

    @Override
    public MandatoGestao deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de mandato inválido.");
        }
        LocalDate encerramento = colunas[8].isEmpty() ? null : LocalDate.parse(colunas[8]);
        return MandatoGestao.recriar(
            colunas[0],
            colunas[1],
            new UnidadeReferencia(EscopoGestao.valueOf(colunas[2]), colunas[3]),
            FuncaoGestao.valueOf(colunas[4]),
            colunas[5],
            LocalDate.parse(colunas[6]),
            LocalDate.parse(colunas[7]),
            encerramento
        );
    }
}
