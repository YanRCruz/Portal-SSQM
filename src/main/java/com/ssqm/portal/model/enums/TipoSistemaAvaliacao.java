package com.ssqm.portal.model.enums;

import com.ssqm.portal.model.domainservices.AvaliadorResultadoFinal;
import com.ssqm.portal.model.domainservices.CalculadoraMedia;
import com.ssqm.portal.model.interfaces.Nota;

public enum TipoSistemaAvaliacao {
    NUMERICO(null, null),
    CONCEITO(null, null);

    private final CalculadoraMedia calculadoraCorrelata;
    private final AvaliadorResultadoFinal avaliadorCorrelato;

    TipoSistemaAvaliacao(CalculadoraMedia calculadoraCorrelata, AvaliadorResultadoFinal avaliadorCorrelato) {
        this.calculadoraCorrelata = calculadoraCorrelata;
        this.avaliadorCorrelato = avaliadorCorrelato;
    }

    public CalculadoraMedia getCalculadoraCorrelata() {
        return calculadoraCorrelata;
    }

    public AvaliadorResultadoFinal getAvaliadorCorrelato() {
        return avaliadorCorrelato;
    }

    public boolean compativelCom(Nota nota) {
        return nota != null && nota.getSistema() == this;
    }
}
