package com.ssqm.portal.model.valueobjects;

public record Ingresso(FormaIngresso forma, ModalidadeIngresso modalidadeIngresso, PeriodoLetivo periodoIngresso, String instituicaoOrigem, NivelEscolaridade escolaridadeAnterior) {
    public String formatado(){
        return "FORMATADO";
    }
}
