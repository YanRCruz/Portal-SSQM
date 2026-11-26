package com.ssqm.portal.controller.navigation.enums;

import com.ssqm.portal.controller.navigation.interfaces.IoInterface;

public enum JanelaDestino implements IoInterface {
    SELECIONAR_PERFIL(ComplexidadeJanela.SIMPLES),
    CADASTRO_DISCENTE(ComplexidadeJanela.INTERMEDIARIO),
    CRIAR_TURMA(ComplexidadeJanela.INTERMEDIARIO),
    LANCAMENTO_NOTAS(ComplexidadeJanela.COMPLEXO),
    LANCAMENTO_FREQUENCIA(ComplexidadeJanela.COMPLEXO);

    private final ComplexidadeJanela dimensao;

    private JanelaDestino(ComplexidadeJanela dimensao) {
        this.dimensao = dimensao;
    }

    public ComplexidadeJanela getComplexidade() {
        return dimensao;
    }
}
