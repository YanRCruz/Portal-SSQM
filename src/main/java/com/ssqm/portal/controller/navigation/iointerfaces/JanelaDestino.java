package com.ssqm.portal.controller.navigation.iointerfaces;

public enum JanelaDestino implements IoInterface {
    SELECIONAR_PERFIL(ComplexidadeJanela.SIMPLES),
    CADASTRO_DISCENTE(ComplexidadeJanela.INTERMEDIARIO),
    CADASTRO_DOCENTE(ComplexidadeJanela.INTERMEDIARIO),
    CADASTRO_TAE(ComplexidadeJanela.INTERMEDIARIO),
    CADASTRO_DISCIPLINA(ComplexidadeJanela.INTERMEDIARIO),
    NOVO_PROTOCOLO(ComplexidadeJanela.INTERMEDIARIO),
    LANCAMENTO_NOTAS(ComplexidadeJanela.COMPLEXO),
    LANCAMENTO_FREQUENCIA(ComplexidadeJanela.COMPLEXO),
    MATRIZ_CURRICULAR(ComplexidadeJanela.COMPLEXO),
    CRIAR_TURMA(ComplexidadeJanela.INTERMEDIARIO);

    private final ComplexidadeJanela dimensao;

    private JanelaDestino(ComplexidadeJanela dimensao) {
        this.dimensao = dimensao;
    }

    public ComplexidadeJanela getComplexidade() {
        return dimensao;
    }
}
