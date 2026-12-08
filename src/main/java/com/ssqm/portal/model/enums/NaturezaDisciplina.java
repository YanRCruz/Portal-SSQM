package com.ssqm.portal.model.enums;

public enum NaturezaDisciplina {
    OBRIGATORIA("Componente de cumprimento obrigatório."),
    OPTATIVA("Componente escolhido entre opções previstas no currículo."),
    ELETIVA("Componente escolhido livremente, conforme as regras do curso.");

    private final String descricao;
    
    NaturezaDisciplina(String descricao) { this.descricao = descricao; }
    public String getDescricao() { return descricao; }
}
