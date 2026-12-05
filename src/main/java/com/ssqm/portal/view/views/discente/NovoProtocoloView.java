package com.ssqm.portal.view.views.discente;

import com.ssqm.portal.controller.controllers.discente.NovoProtocoloController;
import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.parameters.TipoProtocoloNav;
import com.ssqm.portal.view.navigation.loaders.ViewControllerParametrizado;
import javafx.fxml.FXML;

public class NovoProtocoloView implements ViewControllerParametrizado<TipoProtocoloNav> {
    private final NovoProtocoloController controller;

    public NovoProtocoloView(NovoProtocoloController controller) {
        this.controller = controller;
    }

    @Override
    public NovoProtocoloController controladorParametrizado() {
        return controller;
    }

    @FXML
    public void initialize() {
        controller.redefinirEstado();
    }
}
