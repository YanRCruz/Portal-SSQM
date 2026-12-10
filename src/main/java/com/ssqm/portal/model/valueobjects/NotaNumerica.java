package com.ssqm.portal.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.interfaces.Nota;

public record NotaNumerica(BigDecimal valor) implements Nota {

    public NotaNumerica {
        Objects.requireNonNull(valor, "O valor da nota não pode ser nulo.");
        if (valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("A nota não pode ser negativa.");
        }
    }

    @Override
    public TipoSistemaAvaliacao getSistema() {
        return TipoSistemaAvaliacao.NUMERICO;
    }

    public BigDecimal getValor() {
        return valor;
    }
}
