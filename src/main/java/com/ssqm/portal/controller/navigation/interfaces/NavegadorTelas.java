package com.ssqm.portal.controller.navigation.interfaces;

import com.ssqm.portal.controller.navigation.enums.TelaDestino;

public interface NavegadorTelas {
    boolean irParaTela(TelaDestino destino);
    boolean irParaTela(TelaDestino destino, ParametroNavegacao parametro);

    boolean voltarTelaAnterior();
    boolean temTelaAnterior();
    void reiniciarHistoricoTelas(TelaDestino destino);
}
