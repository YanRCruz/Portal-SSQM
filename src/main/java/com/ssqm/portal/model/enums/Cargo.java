package com.ssqm.portal.model.enums;

public enum Cargo {
    PSICOLOGO(ClassificacaoEscolaridadeTAE.E),
    ASSISTENTE_SOCIAL(ClassificacaoEscolaridadeTAE.E),
    AUXILIAR_BIBLIOTECA(ClassificacaoEscolaridadeTAE.C),
    ASSISTENTE_ALUNOS(ClassificacaoEscolaridadeTAE.C),
    ASSISTENTE_ADMIN(ClassificacaoEscolaridadeTAE.D),
    TECNICO_TI(ClassificacaoEscolaridadeTAE.D),
    TECNICO_LABORATORIO(ClassificacaoEscolaridadeTAE.D),
    ANALISTA_TI(ClassificacaoEscolaridadeTAE.E),
    BIBLIOTECARIO(ClassificacaoEscolaridadeTAE.E),
    SECRETARIO_EXECUTIVO(ClassificacaoEscolaridadeTAE.E),
    PEDAGOGO(ClassificacaoEscolaridadeTAE.E);

    private final ClassificacaoEscolaridadeTAE classficacao;

    Cargo(ClassificacaoEscolaridadeTAE classficacao) {
        this.classficacao = classficacao;
    }

    public ClassificacaoEscolaridadeTAE getClassficacao() {
        return classficacao;
    }
}