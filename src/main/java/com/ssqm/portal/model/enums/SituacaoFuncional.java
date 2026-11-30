package com.ssqm.portal.model.enums;

public enum SituacaoFuncional {
    ATIVO(true, true), FERIAS(false, true),
    LICENCA(false, true), ATESTADO(false, true),
    DESLIGADO(false, false);

    private final boolean emExercicio;
    private final boolean vinculoAtivo;

    SituacaoFuncional(boolean emExercicio, boolean vinculoAtivo) {
        this.emExercicio = emExercicio;
        this.vinculoAtivo = vinculoAtivo;
    }

    public boolean isEmExercicio() {
        return emExercicio;
    }

    public boolean isVinculoAtivo() {
        return vinculoAtivo;
    }
}
