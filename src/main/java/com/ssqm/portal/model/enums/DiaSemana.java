package com.ssqm.portal.model.enums;

import java.time.DayOfWeek;

public enum DiaSemana {
    SEG("Segunda-feira", DayOfWeek.MONDAY),
    TER("Terça-feira", DayOfWeek.TUESDAY),
    QUA("Quarta-feira", DayOfWeek.WEDNESDAY),
    QUI("Quinta-feira", DayOfWeek.THURSDAY),
    SEX("Sexta-feira", DayOfWeek.FRIDAY),
    SAB("Sábado", DayOfWeek.SATURDAY);

    private final String descricao;
    private final DayOfWeek day;

    DiaSemana(String descricao, DayOfWeek day) {
        this.descricao = descricao;
        this.day = day;
    }

    public String getDescricao() {
        return descricao;
    }

    public DayOfWeek getDay() {
        return day;
    }

    public static DiaSemana converterDoIngles(DayOfWeek day) {
        if (day == null) {
            throw new IllegalArgumentException("O dia da semana não pode ser nulo.");
        }

        for (DiaSemana dia : values()) {
            if (dia.day == day) {
                return dia;
            }
        }

        throw new IllegalArgumentException("O dia " + day + " não é utilizado nos horários acadêmicos.");
    }
}
