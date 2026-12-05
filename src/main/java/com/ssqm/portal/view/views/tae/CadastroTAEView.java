package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.CadastroTAEController;
import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.parameters.EditarTAENav;
import com.ssqm.portal.view.navigation.loaders.ViewControllerParametrizado;
import javafx.fxml.FXML;

public class CadastroTAEView implements ViewControllerParametrizado<EditarTAENav> {
    private final CadastroTAEController controller;

    public CadastroTAEView(CadastroTAEController controller) {
        this.controller = controller;
    }

    @Override
    public CadastroTAEController controladorParametrizado() {
        return controller;
    }

    @FXML
    public void initialize() {
        controller.redefinirEstado();
    }
}
