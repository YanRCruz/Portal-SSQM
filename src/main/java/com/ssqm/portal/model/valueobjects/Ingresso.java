package com.ssqm.portal.model.valueobjects;

import com.ssqm.portal.model.enums.FormaIngresso;
import com.ssqm.portal.model.enums.ModalidadeIngresso;
import com.ssqm.portal.model.enums.NivelEscolaridade;

public record Ingresso(FormaIngresso forma, ModalidadeIngresso modalidadeIngresso, PeriodoLetivo periodoIngresso, String instituicaoOrigem, NivelEscolaridade escolaridadeAnterior) {
    public String formatado(){
        return "FORMATADO";
    }
}
