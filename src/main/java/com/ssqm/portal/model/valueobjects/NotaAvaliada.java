package com.ssqm.portal.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

import com.ssqm.portal.model.enums.TipoAvaliacao;
import com.ssqm.portal.model.interfaces.Nota;

public record NotaAvaliada(Nota nota, BigDecimal peso, int unidade, TipoAvaliacao tipo) {

    public NotaAvaliada {
        Objects.requireNonNull(peso, "O peso não pode ser nulo.");
        Objects.requireNonNull(tipo, "O tipo da avaliação não pode ser nulo.");
    }

    public boolean isLancada() {
        return nota != null;
    }

    public boolean pertenceAUnidade(int unidade) {
        return this.unidade == unidade;
    }

    public Nota getNota() {
        return nota;
    }

    public BigDecimal getPeso() {
        return peso;
    }

    public int getUnidade() {
        return unidade;
    }

    public TipoAvaliacao getTipo() {
        return tipo;
    }
}
