package com.ssqm.portal.dao.mappers;

import java.util.LinkedHashSet;
import java.util.Set;

import com.ssqm.portal.model.entities.RegraEquivalencia;
import com.ssqm.portal.util.CsvUtils;

public class RegraEquivalenciaMapper implements CsvMapper<RegraEquivalencia> {

    public static final String[] CABECALHO = {
        "ID", "ATIVO", "DISCIPLINA_ALVO_ID", "EQUIVALENTES", "BIDIRECIONAL"
    };

    @Override
    public String[] paraColunas(RegraEquivalencia regra) {
        String[] equivalentes = regra.getConjuntoEquivalenteIds().toArray(new String[0]);
        return new String[] {
            regra.getId(),
            Boolean.toString(regra.isAtivo()),
            regra.getDisciplinaAlvoId(),
            CsvUtils.juntarCamposInternos(equivalentes),
            Boolean.toString(regra.isBidirecional())
        };
    }

    @Override
    public RegraEquivalencia deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de regra de equivalência inválido.");
        }
        String[] valores = CsvUtils.separarCamposInternos(colunas[3]);
        Set<String> equivalentes = new LinkedHashSet<>();
        for (String valor : valores) {
            if (!valor.isEmpty()) {
                equivalentes.add(valor);
            }
        }
        return RegraEquivalencia.recriar(
            colunas[0],
            Boolean.parseBoolean(colunas[1]),
            colunas[2],
            equivalentes,
            Boolean.parseBoolean(colunas[4])
        );
    }
}
