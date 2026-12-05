package com.ssqm.portal.model.enums;

public enum TipoDoc {
    BOLETIM("Boletim Escolar"),
    HISTORICO_ESCOLAR("Histórico Escolar"),
    COMPROVANTE_MATRICULA("Comprovante de Matrícula"),
    DECLARACAO_VINCULO("Declaração de Vínculo Institucional"),
    DIARIO_TURMA("Diário de Classe e Notas");

    private final String titulo;

    TipoDoc(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }
}
