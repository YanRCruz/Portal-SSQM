package com.ssqm.portal.model.enums;

public enum TipoSetor {
    SECRETARIA_GERAL("Secretaria Geral"),
    RECURSOS_HUMANOS("Recursos Humanos"),
    SECRETARIA_DE_CURSO("Secretaria de Curso"),
    BIBLIOTECA("Biblioteca"),
    ASSISTENCIA_ESTUDANTIL("Assistência Estudantil"),
    LABORATORIOS("Laboratórios"),
    INFORMATICA("Tecnologia da Informação");

    private final String nomeOficial;

    TipoSetor(String nomeOficial) {
        this.nomeOficial = nomeOficial;
    }

    public String getNomeOficial() {
        return this.nomeOficial;
    }
}
