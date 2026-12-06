package com.ssqm.portal.model.valueobjects;

import com.ssqm.portal.model.interfaces.PrazoIntegralizacao;

import java.time.Period;
import java.util.Objects;

public record PrazoAnos(Period limiteAnos) implements PrazoIntegralizacao {

    public PrazoAnos {
        Objects.requireNonNull(limiteAnos, "O limite em anos não pode ser nulo.");
        if (limiteAnos.isNegative() || limiteAnos.isZero()) {
            throw new IllegalArgumentException("O prazo deve ser positivo.");
        }
    }

    @Override
    public boolean isEstourado(PeriodoLetivo entrada, PeriodoLetivo atual, int periodosTrancados) {
        validarPeriodos(entrada, atual, periodosTrancados);
        long mesesDecorridos = mesesEntre(entrada, atual) - (periodosTrancados * 6L);
        long limiteMeses = limiteAnos.toTotalMonths();
        return mesesDecorridos > limiteMeses;
    }

    static long mesesEntre(PeriodoLetivo entrada, PeriodoLetivo atual) {
        long diferenca = (atual.ano().getValue() - entrada.ano().getValue()) * 12L;
        int mesEntrada = entrada.semestre().getOrdemCronologica() <= 20 ? 0 : 6;
        int mesAtual = atual.semestre().getOrdemCronologica() <= 20 ? 0 : 6;
        return diferenca + mesAtual - mesEntrada;
    }

    static void validarPeriodos(PeriodoLetivo entrada, PeriodoLetivo atual, int trancados) {
        Objects.requireNonNull(entrada, "O período de entrada não pode ser nulo.");
        Objects.requireNonNull(atual, "O período atual não pode ser nulo.");
        if (trancados < 0) {
            throw new IllegalArgumentException("A quantidade de períodos trancados não pode ser negativa.");
        }
        if (atual.compareTo(entrada) < 0) {
            throw new IllegalArgumentException("O período atual não pode anteceder a entrada.");
        }
    }
}