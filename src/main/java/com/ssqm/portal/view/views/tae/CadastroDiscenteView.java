package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.CadastroDiscenteController;
import com.ssqm.portal.controller.navigation.parameters.EditarDiscenteNav;
import com.ssqm.portal.view.navigation.loaders.ViewControllerParametrizado;
import javafx.fxml.FXML;

public class CadastroDiscenteView implements ViewControllerParametrizado<EditarDiscenteNav> {
    private final CadastroDiscenteController controller;

    public CadastroDiscenteView(CadastroDiscenteController controller) {
        this.controller = controller;
    }

    @Override
    public CadastroDiscenteController controladorParametrizado() {
        return controller;
    }

    @FXML
    public void initialize() {
        controller.redefinirEstado();
    }
}
