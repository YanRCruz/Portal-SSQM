package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.enums.NaturezaDisciplina;

public final class CompCurricular extends Entidade {
    private final String matrizId;
    private final String disciplinaId;
    private final NaturezaDisciplina natureza;
    private final int periodoOtimo;

    public CompCurricular(String matrizId, String disciplinaId, NaturezaDisciplina natureza, int periodoOtimo) {
        super(montarId(matrizId, disciplinaId));

        if (natureza == null) {
            throw new IllegalArgumentException("A natureza do componente curricular não pode ser null.");
        }
        if (periodoOtimo <= 0) {
            throw new IllegalArgumentException("O período ótimo deve ser positivo.");
        }
        this.matrizId = matrizId.trim();
        this.disciplinaId = disciplinaId.trim();
        this.natureza = natureza;
        this.periodoOtimo = periodoOtimo;
    }

    public String getDisciplinaId() {
        return disciplinaId;
    }

    public NaturezaDisciplina getNatureza() {
        return natureza;
    }

    public int getPeriodoOtimo() {
        return periodoOtimo;
    }

    public String getMatrizId() {
        return matrizId;
    }

    private static String montarId(String matrizId, String disciplinaId) {
        if (disciplinaId == null || disciplinaId.isBlank()) {
            throw new IllegalArgumentException("O disciplinaId não pode ser vazio.");
        }
        if (matrizId == null || matrizId.isBlank()) {
            throw new IllegalArgumentException("A matriz não pode ser vazia.");
        }

        return matrizId.trim() + "_" + disciplinaId.trim();
    }
}