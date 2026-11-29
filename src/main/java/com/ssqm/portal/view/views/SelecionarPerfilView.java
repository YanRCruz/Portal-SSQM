package com.ssqm.portal.view.views;

import com.ssqm.portal.controller.controllers.SelecionarPerfilController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;

public class SelecionarPerfilView {
    private final SelecionarPerfilController controller;

    public SelecionarPerfilView(SelecionarPerfilController controller) {
        this.controller = controller;
    }

    @FXML
    void onCancelarButtonClick(ActionEvent event) {
        controller.encerrar();
    }

    @FXML
    void OnEntrarButtonClick(ActionEvent event) {
        controller.entrarDiscente();
    }

    @FXML
    public void initialize() {

    }
}