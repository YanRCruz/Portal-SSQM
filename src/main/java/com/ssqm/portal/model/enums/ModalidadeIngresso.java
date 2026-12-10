package com.ssqm.portal.model.enums;

public enum ModalidadeIngresso {
    AMPLA_CONCORRENCIA("Ampla concorrência"),
    ESCOLA_PUBLICA_RENDA("Escola pública - renda"),
    ESCOLA_PUBLICA_PPI("Escola pública - PPI"),
    PCD("Pessoa com deficiência"),
    QUILOMBOLA_INDIGENA("Quilombola/indígena");

    private final String descricao;

    ModalidadeIngresso(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
