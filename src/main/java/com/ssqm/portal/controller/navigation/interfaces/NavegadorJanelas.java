package com.ssqm.portal.controller.navigation.interfaces;

import com.ssqm.portal.controller.navigation.enums.JanelaDestino;

public interface NavegadorJanelas {
    boolean abrirJanela(JanelaDestino destino, boolean bloquearJanelaPai);
    boolean abrirJanela(JanelaDestino destino, boolean bloquearJanelaPai, ParametroNavegacao parametro);
    void fecharJanela(JanelaDestino janela);
    void reiniciarHistoricoJanelas();
}
