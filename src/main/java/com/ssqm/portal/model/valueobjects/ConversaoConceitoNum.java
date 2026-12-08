package com.ssqm.portal.model.valueobjects;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

import com.ssqm.portal.model.enums.Conceito;

public record ConversaoConceitoNum(List<FaixaConceito> faixas, BigDecimal notaMax) {

    public ConversaoConceitoNum {
        Objects.requireNonNull(faixas, "As faixas não podem ser nulas.");
        Objects.requireNonNull(notaMax, "A nota máxima não pode ser nula.");
        if (notaMax.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("A nota máxima deve ser positiva.");
        }
        faixas = List.copyOf(faixas);
        if (faixas.isEmpty()) {
            throw new IllegalArgumentException("É necessário informar ao menos uma faixa.");
        }
        for (FaixaConceito faixa : faixas) {
            Objects.requireNonNull(faixa, "A lista não pode conter faixas nulas.");
            if (faixa.notaMinima().compareTo(notaMax) > 0 || faixa.valorEquivalente().compareTo(notaMax) > 0) {
                throw new IllegalArgumentException("Uma faixa não pode ultrapassar a nota máxima.");
            }
        }
    }

    public ConversaoConceitoNum(BigDecimal notaMax, List<FaixaConceito> faixas) {
        this(faixas, notaMax);
    }

    public BigDecimal paraNumerico(Conceito conceito) {
        Objects.requireNonNull(conceito, "O conceito não pode ser nulo.");
        for (FaixaConceito faixa : faixas) {
            if (faixa.conceito() == conceito) {
                return faixa.valorEquivalente();
            }
        }
        throw new IllegalArgumentException("Não existe faixa para o conceito " + conceito + ".");
    }

    public Conceito paraConceito(BigDecimal nota) {
        Objects.requireNonNull(nota, "A nota não pode ser nula.");
        if (nota.compareTo(BigDecimal.ZERO) < 0 || nota.compareTo(notaMax) > 0) {
            throw new IllegalArgumentException("A nota está fora da escala configurada.");
        }

        FaixaConceito faixaEscolhida = null;
        for (FaixaConceito faixa : faixas) {
            if (nota.compareTo(faixa.notaMinima()) >= 0) {
                if (faixaEscolhida == null || faixa.notaMinima().compareTo(faixaEscolhida.notaMinima()) > 0) {
                    faixaEscolhida = faixa;
                }
            }
        }

        if (faixaEscolhida == null) {
            throw new IllegalArgumentException("Nenhum conceito corresponde à nota informada.");
        }
        return faixaEscolhida.conceito();
    }

    public List<FaixaConceito> getFaixas() {
        return faixas;
    }

    public BigDecimal getNotaMax() {
        return notaMax;
    }
}
