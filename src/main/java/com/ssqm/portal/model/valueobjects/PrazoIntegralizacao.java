package com.ssqm.portal.model.valueobjects;

public sealed interface PrazoIntegralizacao permits PrazoAnos, PrazoPeriodos {
    boolean isEstourado(PeriodoLetivo periodoEntrada, PeriodoLetivo periodoAtual, int periodosTrancados);
}
