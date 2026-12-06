package com.ssqm.portal.dao.mappers;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.ssqm.portal.model.entities.Avaliacao;
import com.ssqm.portal.model.entities.DiarioAvaliacoes;
import com.ssqm.portal.model.enums.TipoAvaliacao;
import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.util.CsvUtils;

public class DiarioAvaliacoesMapper implements CsvMapper<DiarioAvaliacoes> {

    public static final String[] CABECALHO = {
        "TURMA_ID",
        "SISTEMA_AVALIACAO",
        "AVALIACOES"
    };

    @Override
    public String[] paraColunas(DiarioAvaliacoes diario) {
        if (diario == null) {
            throw new IllegalArgumentException("O diário não pode ser nulo.");
        }

        return paraColunas(diario.getId(), diario);
    }

    public String[] paraColunas(String turmaId, DiarioAvaliacoes diario) {
        if (turmaId == null || diario == null) {
            throw new IllegalArgumentException("Turma e diário são obrigatórios.");
        }

        List<String> lista = new ArrayList<>();

        for (Avaliacao avaliacao : diario.getAvaliacoes()) {
            String[] dadosAvaliacao = {
                avaliacao.getId(),
                avaliacao.getNome(),
                avaliacao.getPeso().toPlainString(),
                avaliacao.getTipo().name(),
                String.valueOf(avaliacao.getUnidade())
            };

            lista.add(CsvUtils.juntarCamposInternos(dadosAvaliacao));
        }

        return new String[] {
            turmaId,diario.getSistemaAvaliacao().name(),CsvUtils.juntarCamposInternos(lista.toArray(new String[0]))
        };
    }

    @Override
    public DiarioAvaliacoes deColunas(String[] colunas) {
        if (colunas == null || colunas.length != 3) {
            throw new IllegalArgumentException("Registro de diário de avaliações inválido.");
        }

        List<Avaliacao> avaliacoes = new ArrayList<>();
        String[] registrosAvaliacao = CsvUtils.separarCamposInternos(colunas[2]);

        for (String registro : registrosAvaliacao) {
            if (registro.isEmpty()) {
                continue;
            }

            String[] dados = CsvUtils.separarCamposInternos(registro);

            if (dados.length != 5) {
                throw new IllegalArgumentException("Avaliação inválida no diário da turma " + colunas[0]);
            }

            Avaliacao avaliacao = Avaliacao.recriar(
                dados[0],
                dados[1],
                new BigDecimal(dados[2]),
                TipoAvaliacao.valueOf(dados[3]),
                Integer.parseInt(dados[4])
            );

            avaliacoes.add(avaliacao);
        }

        return DiarioAvaliacoes.recriar(colunas[0],avaliacoes,TipoSistemaAvaliacao.valueOf(colunas[1]));
    }
}