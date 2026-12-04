package com.ssqm.portal.model.enums;

public enum NivelEnsino {
    TECNICO_INTEGRADO("Técnico integrado", "Ensino fundamental completo"),
    TECNICO_SUBSEQUENTE("Técnico subsequente", "Ensino médio completo"),
    SUPERIOR("Superior", "Ensino médio completo"),
    POS_GRADUACAO("Pós-graduação", "Ensino superior completo");

    private final String descricao;
    private final String escolaridadeExigida;

    NivelEnsino(String descricao, String escolaridadeExigida) {
        this.descricao = descricao;
        this.escolaridadeExigida = escolaridadeExigida;
    }

    public String getDescricao() {
        return descricao;
    }
    public String getEscolaridadeExigida() {
        return escolaridadeExigida;
    }
}
