package com.ssqm.portal.model.valueobjects;

import com.ssqm.portal.model.enums.FormaIngresso;
import com.ssqm.portal.model.enums.ModalidadeIngresso;
import com.ssqm.portal.model.enums.NivelEscolaridade;

public record Ingresso(FormaIngresso forma, ModalidadeIngresso modalidadeIngresso, PeriodoLetivo periodoIngresso, String instituicaoOrigem, NivelEscolaridade escolaridadeAnterior) {
    public Ingresso {
        if (forma == null || modalidadeIngresso == null || periodoIngresso == null || escolaridadeAnterior == null) throw new IllegalArgumentException("Os dados obrigatórios do ingresso não podem ser nulos.");
    }

    public String formatado() { return forma.getDescricao() + " - " + periodoIngresso.formatado(); }
}
