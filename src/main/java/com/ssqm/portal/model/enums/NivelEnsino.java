package com.ssqm.portal.model.enums;

public enum NivelEnsino {
    TECNICO_INTEGRADO("Técnico integrado", NivelEscolaridade.FUNDAMENTAL_COMPLETO),
    TECNICO_SUBSEQUENTE("Técnico subsequente", NivelEscolaridade.MEDIO_COMPLETO),
    SUPERIOR("Superior", NivelEscolaridade.MEDIO_COMPLETO),
    POS_GRADUACAO("Pós-graduação", NivelEscolaridade.SUPERIOR_COMPLETO);

    private final String descricao;
    private final NivelEscolaridade escolaridadeExigida;

    NivelEnsino(String descricao, NivelEscolaridade escolaridadeExigida) {
        this.descricao = descricao;
        this.escolaridadeExigida = escolaridadeExigida;
    }

    public String getDescricao() {
        return descricao;
    }
    public NivelEscolaridade getEscolaridadeExigida() {
        return escolaridadeExigida;
    }
}
