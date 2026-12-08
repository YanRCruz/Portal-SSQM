package com.ssqm.portal.model.enums;

public enum Titulacao {
    GRADUADO("Graduado", 1, false),
    ESPECIALISTA("Especialista", 2, false),
    MESTRE("Mestre", 3, true),
    DOUTOR("Doutor", 4, true),
    POS_DOUTOR("Pós-doutor", 5, true);

    private final String descricao;
    private final int nivelHierarquia;
    private final boolean aptoStrictoSensu;

    Titulacao(String descricao, int nivelHierarquia, boolean aptoStrictoSensu) {
        this.descricao = descricao;
        this.nivelHierarquia = nivelHierarquia;
        this.aptoStrictoSensu = aptoStrictoSensu;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getNivelHierarquia() {
        return nivelHierarquia;
    }

    public boolean isAptoStrictoSensu() {
        return aptoStrictoSensu;
    }

    public boolean isSuperiorOuIgual(Titulacao outra) {
        if (outra == null) return false;
        return nivelHierarquia >= outra.nivelHierarquia;
    }
}

