package com.ssqm.portal.dao.mappers;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.ssqm.portal.model.entities.Avaliacao;
import com.ssqm.portal.model.entities.DiarioAvaliacoes;
import com.ssqm.portal.model.enums.TipoAvaliacao;
import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.util.CsvUtils;

public class DiarioAvaliacoesMapper {

    public static final String[] CABECALHO = {
        "TURMA_ID",
        "SISTEMA_AVALIACAO",
        "AVALIACOES"
    };

    public String[] paraColunas(String turmaId, DiarioAvaliacoes diario) {
        List<String> lista = new ArrayList<>();

        for (Avaliacao a : diario.getAvaliacoes()) {
            lista.add(
                CsvUtils.juntarCamposInternos(
                    new String[] {
                        a.getId(),
                        a.getNome(),
                        a.getPeso().toPlainString(),
                        a.getTipo().name(),
                        String.valueOf(a.getUnidade())
                    }
                )
            );
        }

        return new String[] {
            turmaId,
            diario.getSistemaAvaliacao().name(),
            CsvUtils.juntarCamposInternos(lista.toArray(new String[0]))
        };
    }

    public DiarioAvaliacoes deColunas(String[] x) {
        if (x == null || x.length != 3) {
            throw new IllegalArgumentException("Registro de diário de avaliações inválido.");
        }

        List<Avaliacao> avaliacoes = new ArrayList<>();

        for (String registro : CsvUtils.separarCamposInternos(x[2])) {
            if (registro.isEmpty()) {
                continue;
            }

            String[] v = CsvUtils.separarCamposInternos(registro);
            if (v.length != 5) {
                throw new IllegalArgumentException(
                    "Avaliação inválida no diário da turma " + x[0]
                );
            }

            avaliacoes.add(
                Avaliacao.recriar(
                    v[0],
                    v[1],
                    new BigDecimal(v[2]),
                    TipoAvaliacao.valueOf(v[3]),
                    Integer.parseInt(v[4])
                )
            );
        }

        return DiarioAvaliacoes.recriar(avaliacoes, TipoSistemaAvaliacao.valueOf(x[1]));
    }
}