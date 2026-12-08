package com.ssqm.portal.model.enums;

public enum NivelEscolaridade {
    FUNDAMENTAL_INCOMPLETO("Ensino fundamental incompleto"),
    FUNDAMENTAL_COMPLETO("Ensino fundamental completo"),
    MEDIO_INCOMPLETO("Ensino médio incompleto"),
    MEDIO_COMPLETO("Ensino médio completo"),
    SUPERIOR_INCOMPLETO("Ensino superior incompleto"),
    SUPERIOR_COMPLETO("Ensino superior completo"),
    POS_GRADUACAO("Pós-graduação");

    private final String descricao;

    NivelEscolaridade(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
