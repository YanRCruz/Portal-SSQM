package com.ssqm.portal.model.valueobjects;

import java.util.Objects;
import java.util.Set;

public record ResumoAcademico(
        Set<String> disciplinasAprovadasIds,
        CargaHoraria cargaHorariaCumprida,
        boolean tccAprovado,
        PeriodoLetivo periodoEntrada,
        int periodosTrancados) {

    public ResumoAcademico {
        disciplinasAprovadasIds = Set.copyOf(Objects.requireNonNull(disciplinasAprovadasIds));
        Objects.requireNonNull(cargaHorariaCumprida);
        Objects.requireNonNull(periodoEntrada);

        if (periodosTrancados < 0) {
            throw new IllegalArgumentException("Períodos trancados inválidos.");
        }
    }
}