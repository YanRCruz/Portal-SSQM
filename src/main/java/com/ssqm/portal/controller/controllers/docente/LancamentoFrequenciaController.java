package com.ssqm.portal.controller.controllers.docente;

import com.ssqm.portal.controller.navigation.interfaces.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.interfaces.NavegadorJanelas;

public class LancamentoFrequenciaController {
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    public LancamentoFrequenciaController(NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }
}
