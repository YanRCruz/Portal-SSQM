package com.ssqm.portal.model.valueobjects;

import java.util.Objects;

import com.ssqm.portal.model.enums.TipoPresenca;

public record RegistroPresenca(int quantidadeFaltas, TipoPresenca tipo, String justificativa) {

    public RegistroPresenca {
        Objects.requireNonNull(tipo, "O tipo de presença não pode ser nulo.");
    }

    public static RegistroPresenca criarPresenca() {
        return new RegistroPresenca(0, TipoPresenca.PRESENCA, null);
    }

    public static RegistroPresenca criarFalta(int quantidadeFaltas) {
        if (quantidadeFaltas <= 0) {
            throw new IllegalArgumentException("A quantidade de faltas deve ser positiva.");
        }
        return new RegistroPresenca(quantidadeFaltas, TipoPresenca.FALTA, null);
    }

    public static RegistroPresenca criarFaltaJustificada(int quantidadeFaltas, String justificativa) {
        if (quantidadeFaltas <= 0) {
            throw new IllegalArgumentException("A quantidade de faltas deve ser positiva.");
        }
        if (justificativa == null || justificativa.trim().isEmpty()) {
            throw new IllegalArgumentException("A justificativa não pode ser vazia.");
        }
        return new RegistroPresenca(quantidadeFaltas, TipoPresenca.FALTA_JUSTIFICADA, justificativa);
    }

    public static RegistroPresenca recriar(int quantidadeFaltas,String justificativa, TipoPresenca tipo) {
        Objects.requireNonNull(tipo, "O tipo de presença não pode ser nulo.");
        return new RegistroPresenca(quantidadeFaltas, tipo, justificativa);
    }

    public int getQuantidadeFaltas() {
        return quantidadeFaltas;
    }

    public TipoPresenca getTipo() {
        return tipo;
    }

    public String getJustificativa() {
        return justificativa;
    }
}
