package com.ssqm.portal.model.enums;

public enum Cargo {
    PSICOLOGO,
    ASSISTENTE_SOCIAL,
    AUXILIAR_BIBLIOTECA,
    ASSISTENTE_ALUNOS,
    ASSISTENTE_ADMIN,
    TECNICO_TI,
    TECNICO_LABORATORIO,
    ANALISTA_TI,
    BIBLIOTECARIO,
    SECRETARIO_EXECUTIVO,
    PEDAGOGO;

    private final ClassificacaoEscolaridadeTAE nivel;

    Cargo() {
        this.nivel = null; 
    }

    public ClassificacaoEscolaridadeTAE getNivel() {
        return nivel;
    }
}