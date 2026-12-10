package com.ssqm.portal.model.valueobjects;

import java.util.Objects;

import com.ssqm.portal.model.enums.DiaSemana;

public record HorarioAula(BlocoHorario blocoHorario, DiaSemana diaSemana) {

    public HorarioAula {
        Objects.requireNonNull(blocoHorario, "O bloco de horário não pode ser nulo.");
        Objects.requireNonNull(diaSemana, "O dia da semana não pode ser nulo.");
    }

    public boolean isConflitante(HorarioAula outro) {
        Objects.requireNonNull(outro, "O outro horário não pode ser nulo.");
        return diaSemana == outro.diaSemana && blocoHorario.isConflitante(outro.blocoHorario);
    }

    public BlocoHorario getBlocoHorario() {
        return blocoHorario;
    }

    public DiaSemana getDiaSemana() {
        return diaSemana;
    }
}
