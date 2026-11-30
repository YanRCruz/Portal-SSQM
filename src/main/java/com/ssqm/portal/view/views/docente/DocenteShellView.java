package com.ssqm.portal.view.views.docente;

import com.ssqm.portal.controller.controllers.docente.DocenteShellController;
import com.ssqm.portal.view.navigation.RegistradorBorderPaneSubTelas;
import com.ssqm.portal.view.views.ShellView;

public class DocenteShellView extends ShellView {
    private final DocenteShellController controller;

    public DocenteShellView(DocenteShellController controller, RegistradorBorderPaneSubTelas registrador) {
        super(registrador);
        this.controller = controller;
    }
}
