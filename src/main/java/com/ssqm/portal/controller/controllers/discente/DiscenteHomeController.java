package com.ssqm.portal.controller.controllers.discente;

import com.ssqm.portal.controller.navigation.interfaces.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.interfaces.NavegadorSubTelas;

public class DiscenteHomeController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;

    public DiscenteHomeController(NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
    }
}
