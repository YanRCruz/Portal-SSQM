package com.ssqm.portal.model.enums;

import com.ssqm.portal.model.valueobjects.UnidadeReferencia;

public enum EscopoGestao {
    REITORIA("Reitoria"),
    CAMPUS("Campus"),
    SETOR("Setor"),
    DEPARTAMENTO("Departamento"),
    CURSO("Curso");

    private final String descricao;

    EscopoGestao(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public boolean isCompativelCom(UnidadeReferencia unidadeRef) {
        return unidadeRef != null && this == unidadeRef.escopo();
    }
}
