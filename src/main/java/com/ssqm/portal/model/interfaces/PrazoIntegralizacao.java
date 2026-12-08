package com.ssqm.portal.model.interfaces;

import com.ssqm.portal.model.valueobjects.PeriodoLetivo;
import com.ssqm.portal.model.valueobjects.PrazoAnos;
import com.ssqm.portal.model.valueobjects.PrazoPeriodos;

public sealed interface PrazoIntegralizacao permits PrazoAnos, PrazoPeriodos {
    boolean isEstourado(PeriodoLetivo periodoEntrada, PeriodoLetivo periodoAtual, int periodosTrancados);
}
