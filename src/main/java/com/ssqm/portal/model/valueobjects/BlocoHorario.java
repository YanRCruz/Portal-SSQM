package com.ssqm.portal.model.valueobjects;

import java.time.Duration;
import java.time.LocalTime;
import java.util.Objects;

public record BlocoHorario(String codigo, LocalTime inicio, LocalTime fim, int qteAulas) {

    public BlocoHorario {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("O código do bloco não pode ser vazio.");
        }
        Objects.requireNonNull(inicio, "O início do bloco não pode ser nulo.");
        Objects.requireNonNull(fim, "O fim do bloco não pode ser nulo.");
        if (!fim.isAfter(inicio)) {
            throw new IllegalArgumentException("O fim deve ser posterior ao início.");
        }
        if (qteAulas <= 0) {
            throw new IllegalArgumentException("A quantidade de aulas deve ser positiva.");
        }
    }

    public boolean isConflitante(BlocoHorario outro) {
        Objects.requireNonNull(outro, "O outro bloco não pode ser nulo.");
        return inicio.isBefore(outro.fim) && outro.inicio.isBefore(fim);
    }

    public Duration getDuracao() {
        return Duration.between(inicio, fim);
    }

    public String getCodigo() {
        return codigo;
    }

    public LocalTime getInicio() {
        return inicio;
    }

    public LocalTime getFim() {
        return fim;
    }

    public int getQteAulas() {
        return qteAulas;
    }
}
