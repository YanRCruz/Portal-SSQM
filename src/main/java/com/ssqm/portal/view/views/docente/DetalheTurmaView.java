package com.ssqm.portal.view.views.docente;

import com.ssqm.portal.controller.controllers.docente.DetalheTurmaController;
import com.ssqm.portal.controller.navigation.parameters.DetalheTurmaNav;
import com.ssqm.portal.view.navigation.loaders.ViewControllerParametrizado;

public class DetalheTurmaView implements ViewControllerParametrizado<DetalheTurmaNav> {
    private final DetalheTurmaController controller;

    public DetalheTurmaView(DetalheTurmaController controller) {
        this.controller = controller;
    }

    @Override
    public DetalheTurmaController controladorParametrizado() {
        return controller;
    }
}
