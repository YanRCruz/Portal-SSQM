package com.ssqm.portal.model.enums;

public enum SituacaoMatriculaTurma {
    RESERVADA("RES", "Reservada", true, false),
    EM_CURSO("CUR", "Em curso", true, true),
    TRANCADA("TRA", "Trancada", false, false),
    CANCELADA("CAN", "Cancelada", false, false),
    DISPENSADA("DIS", "Dispensada", false, false),
    CONCLUIDA("CON", "Concluída", false, false);

    private final String sigla;
    private final String descricao;
    private final boolean ocupaVaga;
    private final boolean permiteLancamento;

    SituacaoMatriculaTurma(String sigla, String descricao, boolean ocupaVaga, boolean permiteLancamento) {
        this.sigla = sigla;
        this.descricao = descricao;
        this.ocupaVaga = ocupaVaga;
        this.permiteLancamento = permiteLancamento;
    }

    public String getSigla() {
        return sigla;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean isOcupaVaga() {
        return ocupaVaga;
    }

    public boolean isPermiteLancamento() {
        return permiteLancamento;
    }

    public boolean isFinalizada() {
        return this != RESERVADA && this != EM_CURSO;
    }
}
