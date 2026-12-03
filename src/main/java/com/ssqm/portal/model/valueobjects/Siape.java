package com.ssqm.portal.model.valueobjects;

import java.util.Objects;

public record Siape(String valor) {
    public Siape {
        Objects.requireNonNull(valor, "O SIAPE não pode ser nulo.");
        valor = valor.trim();
        if (valor.isEmpty()) {
            throw new IllegalArgumentException("O SIAPE não pode ser vazio.");
        }
    }

    public String formatado() { return valor; }
    public String valor() { return this.valor; }
}
