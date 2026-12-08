package com.ssqm.portal.model.enums;

public enum FuncaoGestao {
    REITOR("Reitor", true, EscopoGestao.REITORIA, true),
    PRO_REITOR("Pro-Reitor", true, EscopoGestao.REITORIA, false),
    DIRETOR_GERAL("Diretor-Geral", false, EscopoGestao.CAMPUS, true),
    DIRETOR_ENSINO("Diretor de Ensino", true, EscopoGestao.CAMPUS, true),
    CHEFE_SETOR("Chefe de Setor", false, EscopoGestao.SETOR, true),
    CHEFE_DEPARTAMENTO("Chefe de Departamento", true, EscopoGestao.DEPARTAMENTO, true),
    COORDENADOR_CURSO("Coordenador de Curso", true, EscopoGestao.CURSO, true),
    VICE_COORDENADOR_CURSO("Vice-Coordenador de Curso", true, EscopoGestao.CURSO, true);

    private final String descricao;
    private final boolean somenteDocente;
    private final EscopoGestao escopo;
    private final boolean cargoUnico;

    FuncaoGestao(String descricao, boolean somenteDocente, EscopoGestao escopo, boolean cargoUnico) {
        this.descricao = descricao;
        this.somenteDocente = somenteDocente;
        this.escopo = escopo;
        this.cargoUnico = cargoUnico;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public boolean isSomenteDocente() {
        return this.somenteDocente;
    }

    public EscopoGestao getEscopo() {
        return this.escopo;
    }

    public boolean isCargoUnico() {
        return this.cargoUnico;
    }
}
