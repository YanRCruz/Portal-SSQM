package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.CadastroDocenteController;
import com.ssqm.portal.controller.navigation.parameters.EditarDocenteNav;
import com.ssqm.portal.view.navigation.loaders.ViewControllerParametrizado;
import javafx.fxml.FXML;

public class CadastroDocenteView implements ViewControllerParametrizado<EditarDocenteNav> {
    private final CadastroDocenteController controller;

    public CadastroDocenteView(CadastroDocenteController controller) {
        this.controller = controller;
    }

    @Override
    public CadastroDocenteController controladorParametrizado() {
        return controller;
    }

    @FXML
    public void initialize() {
        controller.redefinirEstado();
    }
}
