package com.ssqm.portal.model.valueobjects;

import com.ssqm.portal.model.enums.SemestreLetivo;
import java.time.Year;
import java.util.Objects;

public record PeriodoLetivo(Year ano, SemestreLetivo semestre)
        implements Comparable<PeriodoLetivo> {

    public PeriodoLetivo {
        Objects.requireNonNull(ano, "O ano não pode ser nulo.");
        Objects.requireNonNull(semestre, "O semestre não pode ser nulo.");
    }

    public String formatado() {
        return ano + "-" + semestre.getCodigo();
    }

    public static PeriodoLetivo parsePeriodo(String periodo) {
        if (periodo == null || periodo.trim().isEmpty()) {
            throw new IllegalArgumentException("O período letivo não pode ser vazio.");
        }

        String valor = periodo.trim();
        int separador = valor.indexOf('-');
        if (separador <= 0 || separador == valor.length() - 1) {
            throw new IllegalArgumentException("Use o formato AAAA-código do semestre, por exemplo 2026-1.");
        }

        Year ano = Year.parse(valor.substring(0, separador));
        SemestreLetivo semestre = SemestreLetivo.parse(valor.substring(separador + 1));
        return new PeriodoLetivo(ano, semestre);
    }

    @Override
    public int compareTo(PeriodoLetivo outro) {
        Objects.requireNonNull(outro, "O período de comparação não pode ser nulo.");
        int comparacaoAno = ano.compareTo(outro.ano);
        if (comparacaoAno != 0) {
            return comparacaoAno;
        }
        return Integer.compare(semestre.getOrdemCronologica(), outro.semestre.getOrdemCronologica());
    }

    public PeriodoLetivo proximo() {
        if (semestre == SemestreLetivo.FERIAS_VERAO) {
            return new PeriodoLetivo(ano.plusYears(1), SemestreLetivo.SEM_1);
        }
        return new PeriodoLetivo(ano, semestre.proximo());
    }

    public PeriodoLetivo proximoRegular() {
        if (semestre == SemestreLetivo.SEM_2 || semestre == SemestreLetivo.FERIAS_VERAO) {
            return new PeriodoLetivo(ano.plusYears(1), SemestreLetivo.SEM_1);
        }
        return new PeriodoLetivo(ano, SemestreLetivo.SEM_2);
    }

    public Year getAno() {
        return ano;
    }

    public SemestreLetivo getSemestre() {
        return semestre;
    }
}
