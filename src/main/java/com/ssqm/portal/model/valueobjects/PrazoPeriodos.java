package com.ssqm.portal.model.valueobjects;

import java.util.Objects;

import com.ssqm.portal.model.enums.SemestreLetivo;
import com.ssqm.portal.model.interfaces.PrazoIntegralizacao;

public record PrazoPeriodos(int limitePeriodos) implements PrazoIntegralizacao {

    public PrazoPeriodos {
        if (limitePeriodos <= 0) {
            throw new IllegalArgumentException("O limite de períodos deve ser positivo.");
        }
    }

    @Override
    public boolean isEstourado(PeriodoLetivo entrada, PeriodoLetivo atual, int periodosTrancados) {
        Objects.requireNonNull(entrada, "O período de entrada não pode ser nulo.");
        Objects.requireNonNull(atual, "O período atual não pode ser nulo.");
        if (periodosTrancados < 0) {
            throw new IllegalArgumentException("A quantidade de períodos trancados não pode ser negativa.");
        }
        if (atual.compareTo(entrada) < 0) {
            throw new IllegalArgumentException("O período atual não pode anteceder a entrada.");
        }

        long diferenca = indice(atual) - indice(entrada) - periodosTrancados;
        return diferenca > limitePeriodos;
    }

    private static long indice(PeriodoLetivo periodo) {
        int semestre = (periodo.semestre() == SemestreLetivo.SEM_1 || periodo.semestre() == SemestreLetivo.FERIAS_INVERNO) ? 0 : 1;
        return periodo.ano().getValue() * 2L + semestre;
    }
}