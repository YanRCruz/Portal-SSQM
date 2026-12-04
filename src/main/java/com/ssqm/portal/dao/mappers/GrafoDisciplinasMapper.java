package com.ssqm.portal.dao.mappers;

import com.ssqm.portal.model.entities.CompCurricular;
import com.ssqm.portal.model.entities.GrafoDisciplinas;
import com.ssqm.portal.model.enums.NaturezaDisciplina;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GrafoDisciplinasMapper {

    public static final String[] CABECALHO = {
        "TIPO",
        "DISCIPLINA_ID",
        "NATUREZA",
        "PERIODO_OTIMO",
        "RELACIONADA_ID"
    };

    public List<String[]> paraLinhas(GrafoDisciplinas grafo) {
        List<String[]> linhas = new ArrayList<>();

        for (CompCurricular componente : grafo.getVertices()) {
            linhas.add(
                new String[] {
                    "VERTICE",
                    componente.getDisciplinaId(),
                    componente.getNatureza().name(),
                    String.valueOf(componente.getPeriodoOtimo()),
                    ""
                }
            );
        }

        for (CompCurricular componente : grafo.getVertices()) {
            for (CompCurricular pre : grafo.getPreRequisitos(componente)) {
                linhas.add(
                    new String[] {
                        "PRE",
                        componente.getDisciplinaId(),
                        "",
                        "",
                        pre.getDisciplinaId()
                    }
                );
            }

            for (CompCurricular co : grafo.getCoRequisitos(componente)) {
                if (componente.getDisciplinaId().compareTo(co.getDisciplinaId()) < 0) {
                    linhas.add(
                        new String[] {
                            "CO",
                            componente.getDisciplinaId(),
                            "",
                            "",
                            co.getDisciplinaId()
                        }
                    );
                }
            }
        }

        return linhas;
    }

    public GrafoDisciplinas deLinhas(List<String[]> linhas) {
        GrafoDisciplinas grafo = new GrafoDisciplinas();
        Map<String, CompCurricular> componentes = new HashMap<>();

        for (String[] colunas : linhas) {
            if (colunas.length >= 5 && "VERTICE".equals(colunas[0])) {
                CompCurricular componente = new CompCurricular(
                    colunas[1],
                    NaturezaDisciplina.valueOf(colunas[2]),
                    Integer.parseInt(colunas[3])
                );
                grafo.addComponente(componente);
                componentes.put(colunas[1], componente);
            }
        }

        for (String[] colunas : linhas) {
            if (colunas.length < 5 || (!"PRE".equals(colunas[0]) && !"CO".equals(colunas[0]))) {
                continue;
            }

            CompCurricular origem = componentes.get(colunas[1]);
            CompCurricular destino = componentes.get(colunas[4]);

            if (origem == null || destino == null) {
                throw new IllegalArgumentException(
                    "Aresta referencia componente inexistente no grafo."
                );
            }

            if ("PRE".equals(colunas[0])) {
                grafo.addPreRequisito(origem, destino);
            } else {
                grafo.addCoRequisito(origem, destino);
            }
        }

        return grafo;
    }
}