package com.ssqm.portal.model.enums;

public enum TipoAproveitamentoCH {
    ATIVIDADE_COMPLEMENTAR("Atividade complementar"),
    PRATICA_PROFISSIONAL("Prática profissional"),
    ESTAGIO_SUPERVISIONADO("Estágio supervisionado"),
    EXTENSAO("Extensão");

    private final String descricao;

    TipoAproveitamentoCH(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
