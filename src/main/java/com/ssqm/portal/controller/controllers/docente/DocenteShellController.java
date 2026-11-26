package com.ssqm.portal.controller.controllers.docente;

import com.ssqm.portal.controller.controllers.ShellController;
import com.ssqm.portal.controller.navigation.interfaces.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.interfaces.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.interfaces.NavegadorSubTelas;
import com.ssqm.portal.controller.navigation.interfaces.NavegadorTelas;

public class DocenteShellController extends ShellController {
    private final NavegadorTelas navegador;
    private final NavegadorSubTelas subNavegador;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    public DocenteShellController(NavegadorTelas navegador, NavegadorSubTelas subNavegador, NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegador = navegador;
        this.subNavegador = subNavegador;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }
}
