package com.ssqm.portal.model.valueobjects;

import java.time.Duration;
import java.util.Objects;

public record Assunto(int ordem, String titulo, String detalhamento, Duration cargaHorariaEstimada) {
    public Assunto {
        if (ordem <= 0) throw new IllegalArgumentException("A ordem deve ser positiva.");
        
        if (titulo == null || titulo.isBlank()) throw new IllegalArgumentException("O título não pode ser vazio.");

        Objects.requireNonNull(detalhamento, "O detalhamento não pode ser nulo.");
        Objects.requireNonNull(cargaHorariaEstimada, "A carga horária estimada não pode ser nula.");

        if (cargaHorariaEstimada.isNegative()) throw new IllegalArgumentException("A carga horária não pode ser negativa.");

        titulo = titulo.trim();
        detalhamento = detalhamento.trim();
    }
}
