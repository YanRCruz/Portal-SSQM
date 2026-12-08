package com.ssqm.portal.model.enums;

public enum FormaIngresso {
    SISU("SISU"),
    VESTIBULAR("Vestibular"),
    TRANSFERENCIA_EXTERNA("Transferência externa"),
    TRANSFERENCIA_INTERNA("Transferência interna"),
    PORTADOR_DIPLOMA("Portador de diploma"),
    REOPCAO("Reopção"),
    SORTEIO("Sorteio"),
    PROCESSO_SELETIVO("Processo seletivo");

    private final String descricao;

    FormaIngresso(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
