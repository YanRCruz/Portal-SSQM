package com.ssqm.portal.model.valueobjects;

import java.util.Objects;

import com.ssqm.portal.model.interfaces.Lecionavel;

public record AreaConhecimento(String codigoCapes, String nome) implements Lecionavel {
    public AreaConhecimento {
        Objects.requireNonNull(codigoCapes, "O código CAPES não pode ser nulo.");
        Objects.requireNonNull(nome, "O nome não pode ser nulo.");
        codigoCapes = codigoCapes.trim();
        nome = nome.trim();
        if (!codigoCapes.matches("[A-Z0-9]\\.[A-Z0-9]{2}\\.[A-Z0-9]{2}\\.[A-Z0-9]{2}-[A-Z0-9]")) {
            throw new IllegalArgumentException("O código CAPES deve seguir o formato X.XX.XX.XX-X.");
        }
        if (nome.isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }
    }

    public String getCodigoCapes() { return codigoCapes; }
    public String getNome() { return nome; }

    @Override
    public String identificador() { return codigoCapes; }

    @Override
    public AreaConhecimento areaConhecimento() { return this; }
}
