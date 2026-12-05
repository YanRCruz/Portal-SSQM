package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.MatrizCurricularController;
import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.parameters.MatrizCurricularNav;
import com.ssqm.portal.view.navigation.loaders.ViewControllerParametrizado;
import javafx.fxml.FXML;

public class MatrizCurricularView implements ViewControllerParametrizado<MatrizCurricularNav> {
    private final MatrizCurricularController controller;

    public MatrizCurricularView(MatrizCurricularController controller) {
        this.controller = controller;
    }

    @Override
    public ControllerParametrizado<MatrizCurricularNav> controladorParametrizado() {
        return controller;
    }

    @FXML
    public void initialize() {
        controller.redefinirEstado();
    }
}
