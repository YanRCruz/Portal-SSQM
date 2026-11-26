package com.ssqm.portal.view.views.docente;

import com.ssqm.portal.controller.controllers.docente.DocenteShellController;
import com.ssqm.portal.view.navigation.RegistradorBorderPaneSubTelas;
import com.ssqm.portal.view.views.ShellView;

public class DocenteShellView extends ShellView {
    private final DocenteShellController controller;
    private final RegistradorBorderPaneSubTelas registrador;

    public DocenteShellView(DocenteShellController controller, RegistradorBorderPaneSubTelas registrador) {
        this.controller = controller;
        this.registrador = registrador;
    }
}
