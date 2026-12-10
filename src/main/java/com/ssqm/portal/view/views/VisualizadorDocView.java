package com.ssqm.portal.view.views;

import com.ssqm.portal.controller.controllers.VisualizadorDocController;
import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.parameters.VisualizarDocNav;
import com.ssqm.portal.view.navigation.loaders.ViewControllerParametrizado;

public class VisualizadorDocView implements ViewControllerParametrizado<VisualizarDocNav> {
    private final VisualizadorDocController controller;

    public VisualizadorDocView(VisualizadorDocController controller) {
        this.controller = controller;
    }

    @Override
    public VisualizadorDocController controladorParametrizado() {
        return controller;
    }
}
