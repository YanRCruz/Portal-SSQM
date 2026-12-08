package com.ssqm.portal.controller.navigation.navigators;

import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;

public interface NavegadorJanelas {
    boolean abrirJanela(JanelaDestino destino, boolean bloquearJanelaPai);
    boolean abrirJanela(JanelaDestino destino, boolean bloquearJanelaPai, ParametroNavegacao parametro);
    void fecharJanela(JanelaDestino janela);
    void reiniciarHistoricoJanelas();
}
