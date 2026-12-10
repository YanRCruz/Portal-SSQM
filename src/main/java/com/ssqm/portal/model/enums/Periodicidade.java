package com.ssqm.portal.model.enums;

public enum Periodicidade {
    ANUAL("anual"),
    SEMESTRAL("semestral"),
    MODULAR("modular");

    private final String descricao;
    
    Periodicidade(String descricao) { this.descricao = descricao; }
    public String getDescricao() { return descricao; }
}
