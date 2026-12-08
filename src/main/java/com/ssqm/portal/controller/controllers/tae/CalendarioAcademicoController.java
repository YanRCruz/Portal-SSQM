package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class CalendarioAcademicoController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;

    public CalendarioAcademicoController(NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
    }
}
