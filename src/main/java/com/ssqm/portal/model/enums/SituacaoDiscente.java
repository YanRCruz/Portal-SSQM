package com.ssqm.portal.model.enums;

public enum SituacaoDiscente {
    MATRICULADO(true, true), TRANCADO(false, true),
    JUBILADO(false, false), CONCLUIDO(false, false),
    DESLIGADO(false, false);

    public final boolean podeMatricular;
    public final boolean vinculoAtivo;

    SituacaoDiscente(boolean podeMatricular, boolean vinculoAtivo) {
        this.podeMatricular = podeMatricular;
        this.vinculoAtivo = vinculoAtivo;
    }

    public boolean isPodeMatricular() {
        return podeMatricular;
    }

    public boolean isVinculoAtivo() {
        return vinculoAtivo;
    }
}
