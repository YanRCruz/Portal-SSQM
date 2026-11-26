package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.TAEShellController;
import com.ssqm.portal.view.navigation.RegistradorBorderPaneSubTelas;
import com.ssqm.portal.view.views.ShellView;

public class TAEShellView extends ShellView {
    private final TAEShellController controller;
    private final RegistradorBorderPaneSubTelas registrador;

    public TAEShellView(TAEShellController controller, RegistradorBorderPaneSubTelas registrador) {
        this.controller = controller;
        this.registrador = registrador;
    }
}
