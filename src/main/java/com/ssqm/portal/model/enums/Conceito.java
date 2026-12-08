package com.ssqm.portal.model.enums;

public enum Conceito {
    A("Conceito A", 5),
    B("Conceito B", 4),
    C("Conceito C", 3),
    D("Conceito D", 2),
    E("Conceito E", 1);

    private final String descricao;
    private final int nivel;

    Conceito(String descricao, int nivel) {
        this.descricao = descricao;
        this.nivel = nivel;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getNivel() {
        return nivel;
    }

    public boolean isSuperiorA(Conceito outro) {
        if (outro == null) {
            throw new IllegalArgumentException("O conceito de comparação não pode ser nulo.");
        }
        return nivel > outro.nivel;
    }

    public boolean isSuperiorOuIgualA(Conceito outro) {
        if (outro == null) {
            throw new IllegalArgumentException("O conceito de comparação não pode ser nulo.");
        }
        return nivel >= outro.nivel;
    }
}
