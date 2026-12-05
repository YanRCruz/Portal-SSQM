package com.ssqm.portal.controller.navigation.navigators;

import com.ssqm.portal.controller.navigation.iointerfaces.TelaDestino;

public interface NavegadorTelas {
    boolean irParaTela(TelaDestino destino);
    boolean irParaTela(TelaDestino destino, ParametroNavegacao parametro);

    boolean voltarTelaAnterior();
    boolean temTelaAnterior();

    void reiniciarHistoricoTelas(TelaDestino destino);
    void reiniciarHistoricoTelas(TelaDestino destino, ParametroNavegacao parametro);
}
