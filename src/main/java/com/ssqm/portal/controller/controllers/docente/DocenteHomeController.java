package com.ssqm.portal.controller.controllers.docente;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class DocenteHomeController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;

    public DocenteHomeController(NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
    }
}
