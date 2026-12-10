package com.ssqm.portal.model.enums;

public enum Sexo {
    FEMININO('F', "Feminino"),
    MASCULINO('M', "Masculino");

    private final char siglaMEC;
    private final String descricao;

    Sexo(char siglaMEC, String descricao) {
        this.siglaMEC = siglaMEC;
        this.descricao = descricao;
    }

    public char getSiglaMEC() {
        return siglaMEC;
    }

    public String getDescricao() {
        return descricao;
    }
}
