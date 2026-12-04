package com.ssqm.portal.model.enums;

public enum RegimeEnsino {
    SERIADO("Organização curricular em séries ou períodos previamente estruturados."),
    CREDITO("Organização curricular baseada no cumprimento de créditos.");

    private final String descricao;
    
    RegimeEnsino(String descricao) { this.descricao = descricao; }
    public String getDescricao() { return descricao; }
}
