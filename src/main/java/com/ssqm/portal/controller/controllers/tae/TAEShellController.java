package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.controllers.ShellController;
import com.ssqm.portal.controller.navigation.interfaces.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.interfaces.NavegadorSubTelas;
import com.ssqm.portal.controller.navigation.interfaces.NavegadorTelas;

public class TAEShellController extends ShellController {
    private final NavegadorTelas navegador;
    private final NavegadorSubTelas subNavegador;
    private final ExibidorMensagem exibidor;

    public TAEShellController(NavegadorTelas navegador, NavegadorSubTelas subNavegador, ExibidorMensagem exibidor) {
        this.navegador = navegador;
        this.subNavegador = subNavegador;
        this.exibidor = exibidor;
    }
}
