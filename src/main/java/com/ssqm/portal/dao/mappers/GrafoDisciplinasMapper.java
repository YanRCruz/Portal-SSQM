package com.ssqm.portal.dao.mappers;

import com.ssqm.portal.model.entities.CompCurricular;
import com.ssqm.portal.model.entities.GrafoDisciplinas;
import com.ssqm.portal.model.enums.NaturezaDisciplina;

import java.util.*;

public class GrafoDisciplinasMapper {

    public static final String[] CABECALHO = {
        "TIPO",
        "DISCIPLINA_ID",
        "NATUREZA",
        "PERIODO_OTIMO",
        "RELACIONADA_ID"
    };

    public List<String[]> paraLinhas(GrafoDisciplinas grafo) {
        if (grafo == null) {
            throw new IllegalArgumentException("O grafo não pode ser null.");
        }

        List<String[]> linhas = new ArrayList<>();
        String matrizIdReferencia = null;

        for (CompCurricular componente : grafo.getVertices()) {
            if (matrizIdReferencia == null) {
                matrizIdReferencia = componente.getMatrizId();
            } else if (!matrizIdReferencia.equals(componente.getMatrizId())) {
                throw new IllegalStateException("O grafo contém componentes de matrizes distintas.");
            }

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

    public GrafoDisciplinas deLinhas(String matrizId, List<String[]> linhas) {
        if (matrizId == null || matrizId.isBlank()) {
            throw new IllegalArgumentException("O id da matriz é obrigatório para reconstruir o grafo.");
        }

        GrafoDisciplinas grafo = new GrafoDisciplinas();
        if (linhas == null || linhas.isEmpty()) {
            return grafo;
        }

        int indiceInicial = Arrays.equals(linhas.get(0), CABECALHO) ? 1 : 0;
        Map<String, CompCurricular> componentes = new HashMap<>();

        for (int i = indiceInicial; i < linhas.size(); i++) {
            String[] colunas = linhas.get(i);
            if (colunas == null || colunas.length == 0 || colunas[0].isBlank()) {
                continue;
            }

            String tipo = colunas[0].trim();
            if (!"VERTICE".equals(tipo)) {
                continue;
            }

            if (colunas.length < 4) {
                throw new IllegalArgumentException("Linha VERTICE mal-formada no grafo da matriz: " + matrizId);
            }

            String disciplinaId = colunas[1].trim();
            NaturezaDisciplina natureza = NaturezaDisciplina.valueOf(colunas[2].trim());
            int periodoOtimo = Integer.parseInt(colunas[3].trim());

            CompCurricular compCurricular = new CompCurricular(matrizId, disciplinaId, natureza, periodoOtimo);
            if (componentes.put(disciplinaId, compCurricular) != null) {
                throw new IllegalArgumentException("Disciplina duplicada no grafo da matriz " + matrizId + ": " + disciplinaId);
            }

            grafo.addComponente(compCurricular);
        }

        for (int i = indiceInicial; i < linhas.size(); i++) {
            String[] colunas = linhas.get(i);

            if (colunas == null || colunas.length == 0 || colunas[0].isBlank()) {
                continue;
            }

            String tipo = colunas[0].trim();
            if ("VERTICE".equals(tipo)) {
                continue;
            }

            if (!"PRE".equals(tipo) && !"CO".equals(tipo)) {
                throw new IllegalArgumentException("Tipo de registro desconhecido no grafo: " + tipo);
            }

            if (colunas.length < 5) {
                throw new IllegalArgumentException("Linha mal-formada no grafo da matriz: " + matrizId);
            }

            CompCurricular origem = componentes.get(colunas[1].trim()), destino = componentes.get(colunas[4].trim());

            if (origem == null || destino == null) {
                throw new IllegalArgumentException("Aresta referencia disciplina inexistente na matriz: " + matrizId);
            }

            if ("PRE".equals(tipo)) {
                grafo.addPreRequisito(origem, destino);
            } else {
                grafo.addCoRequisito(origem, destino);
            }
        }

        /*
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
        */
        return grafo;
    }
}