package com.ssqm.portal.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

import com.ssqm.portal.model.enums.Conceito;

public record FaixaConceito(Conceito conceito, BigDecimal notaMinima, BigDecimal valorEquivalente) {

    public FaixaConceito {
        Objects.requireNonNull(conceito, "O conceito não pode ser nulo.");
        Objects.requireNonNull(notaMinima, "A nota mínima não pode ser nula.");
        Objects.requireNonNull(valorEquivalente, "O valor equivalente não pode ser nulo.");
    }

    public Conceito getConceito() {
        return conceito;
    }

    public BigDecimal getNotaMinima() {
        return notaMinima;
    }

    public BigDecimal getValorEquivalente() {
        return valorEquivalente;
    }
}
