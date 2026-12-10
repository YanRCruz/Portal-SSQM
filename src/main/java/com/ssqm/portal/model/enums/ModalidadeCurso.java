package com.ssqm.portal.model.enums;

public enum ModalidadeCurso {
    PRESENCIAL("Presencial"),
    EAD("Educação a distância"),
    SEMI_PRESENCIAL("Semi-presencial");

    private final String descricao;

    ModalidadeCurso(String descricao) { this.descricao = descricao; }
    public String getDescricao() { return descricao; }
}
