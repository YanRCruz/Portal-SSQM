package com.ssqm.portal.model.enums;

import com.ssqm.portal.model.domainservices.CalculadoraMedia;
import com.ssqm.portal.model.interfaces.AvaliadorResultadoFinal;
import com.ssqm.portal.model.valueobjects.Nota;

public enum TipoSistemaAvaliacao {
    // mudar as referncias q ta como null depois de criar a calculadora
    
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
