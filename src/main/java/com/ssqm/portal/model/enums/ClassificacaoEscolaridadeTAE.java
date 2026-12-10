package com.ssqm.portal.model.enums;

public enum ClassificacaoEscolaridadeTAE {
    A("Ensino Fundamental Incompleto"),
    B("Ensino Fundamental"),
    C("Ensino Fundamental Completo/ Médio"),
    D("Ensino Médio Completo/ Técnico"),
    E("Ensino Superior Completo");

    private final String escolaridadeExigida;

    ClassificacaoEscolaridadeTAE(String escolaridadeExigida) {
        this.escolaridadeExigida = escolaridadeExigida;
    }

    public String getEscolaridadeExigida() {
        return escolaridadeExigida;
    }
}
