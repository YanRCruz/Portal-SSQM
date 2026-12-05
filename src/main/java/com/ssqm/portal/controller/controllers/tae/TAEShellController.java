package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.controllers.ShellController;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;

public class TAEShellController extends ShellController {
    private final NavegadorSubTelas subNavegador;

    public TAEShellController(NavegadorTelas navegador, NavegadorSubTelas subNavegador, ExibidorMensagem exibidor) {
        super(navegador, exibidor);
        this.subNavegador = subNavegador;
    }
}
