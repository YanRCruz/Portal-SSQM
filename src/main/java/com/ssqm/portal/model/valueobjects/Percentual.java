package com.ssqm.portal.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

public record Percentual(BigDecimal valor) {
    private static final BigDecimal CEM = new BigDecimal("100");
    private static final BigDecimal ZERO = BigDecimal.ZERO;

    public Percentual {
        Objects.requireNonNull(valor, "O valor percentual não pode ser nulo.");
        if (valor.compareTo(ZERO) < 0 || valor.compareTo(CEM) > 0) {
            throw new IllegalArgumentException("O percentual deve estar entre 0 e 100.");
        }
    }

    public static Percentual converterDe0a1(BigDecimal valor) {
        Objects.requireNonNull(valor, "O valor não pode ser nulo.");
        if (valor.compareTo(ZERO) < 0 || valor.compareTo(BigDecimal.ONE) > 0) {
            throw new IllegalArgumentException("O valor deve estar entre 0 e 1.");
        }
        return new Percentual(valor.multiply(CEM));
    }

    public static Percentual converterDe0a100(BigDecimal valor) {
        return new Percentual(valor);
    }

    public boolean isMaiorOuIgualA(Percentual outro) {
        Objects.requireNonNull(outro, "O outro percentual não pode ser nulo.");
        return valor.compareTo(outro.valor) >= 0;
    }

    public BigDecimal getValorDe0a100() {
        return valor;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public static BigDecimal getCEM() {
        return CEM;
    }
}
