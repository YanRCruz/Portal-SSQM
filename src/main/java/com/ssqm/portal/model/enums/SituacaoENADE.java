package com.ssqm.portal.model.enums;

public enum SituacaoENADE {
    REGULAR("Regular", true),
    DISPENSADO("Dispensado", true),
    IRREGULAR("Irregular", false);

    private final String descricao;
    private final boolean aptoConcluir;

    SituacaoENADE(String descricao, boolean aptoConcluir) {
        this.descricao = descricao;
        this.aptoConcluir = aptoConcluir;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean isAptoConcluir() {
        return aptoConcluir;
    }
}
