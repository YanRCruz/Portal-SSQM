package com.ssqm.portal.model.enums;

public enum VinculoDocente {
    EFETIVO(true),
    SUBSTITUTO(false),
    VISITANTE(false);

    private final boolean aptoCoordenacao;

    VinculoDocente(boolean aptoCoordenacao) {
        this.aptoCoordenacao = aptoCoordenacao;
    }

    public boolean isAptoCoordenacao() {
        return aptoCoordenacao;
    }
}
