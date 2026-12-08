package com.ssqm.portal.model.valueobjects;

import com.ssqm.portal.model.interfaces.OrigemAproveitamento;
import java.util.Objects;

public record OrigemExterna(String nomeDisciplina, String instituicaoExterna) implements OrigemAproveitamento {

    public OrigemExterna {
        if (nomeDisciplina == null || nomeDisciplina.isBlank() || instituicaoExterna == null || instituicaoExterna.isBlank()) {
            throw new IllegalArgumentException("Dados da disciplina externa inválidos.");
        }

        nomeDisciplina = nomeDisciplina.trim();
        instituicaoExterna = instituicaoExterna.trim();
    }
}