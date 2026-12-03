package com.ssqm.portal.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.interfaces.Nota;

public record NotaNumerica(BigDecimal valor) implements Nota {

    public NotaNumerica {
        Objects.requireNonNull(valor, "O valor da nota não pode ser nulo.");
    }

    @Override
    public TipoSistemaAvaliacao getSistema() {
        return TipoSistemaAvaliacao.NUMERICO;
    }

    public BigDecimal getValor() {
        return valor;
    }
}
