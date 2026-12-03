package com.ssqm.portal.model.valueobjects;

import java.util.Objects;

public record AreaConhecimento(
        String codigoCapes,
        String descricao) {

    public AreaConhecimento {
        Objects.requireNonNull(codigoCapes,"O codigo CAPES nao pode ser nulo.");

        Objects.requireNonNull(descricao,"A descricao nao pode ser nula.");

        codigoCapes = codigoCapes.trim();
        descricao = descricao.trim();

        if (codigoCapes.isEmpty()) {
            throw new IllegalArgumentException("O codigo CAPES nao pode ser vazio.");
        }

        if (descricao.isEmpty()) {
            throw new IllegalArgumentException("A descricao nao pode ser vazia.");
        }
    }

    public String getCodigoCapes() {
        return codigoCapes;
    }

    public String getDescricao() {
        return descricao;
    }
}