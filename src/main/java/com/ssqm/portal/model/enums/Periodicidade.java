package com.ssqm.portal.model.enums;

public enum Periodicidade {
    ANUAL("Oferta organizada em ciclos anuais."),
    SEMESTRAL("Oferta organizada em semestres."),
    MODULAR("Oferta organizada em módulos.");

    private final String descricao;
    
    Periodicidade(String descricao) { this.descricao = descricao; }
    public String getDescricao() { return descricao; }
}
