package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.enums.NaturezaDisciplina;
import java.util.Objects;

public final class CompCurricular {

    private final String disciplinaId;
    private final NaturezaDisciplina natureza;
    private final int periodoOtimo;

    public CompCurricular(String disciplinaId, NaturezaDisciplina natureza, int periodoOtimo) {
        if (disciplinaId == null || disciplinaId.isBlank()) {
            throw new IllegalArgumentException("O disciplinaId não pode ser vazio.");
        }
        Objects.requireNonNull(natureza, "A natureza não pode ser nula.");
        if (periodoOtimo <= 0) {
            throw new IllegalArgumentException("O período ótimo deve ser positivo.");
        }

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

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof CompCurricular c && disciplinaId.equals(c.disciplinaId));
    }

    @Override
    public int hashCode() {
        return disciplinaId.hashCode();
    }
}