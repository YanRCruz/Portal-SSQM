package com.ssqm.portal.view.views.discente;

import com.ssqm.portal.controller.controllers.discente.DiscenteHomeController;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class DiscenteHomeView {
    private final DiscenteHomeController controller;

    @FXML private Label lblInicio;

    public DiscenteHomeView(DiscenteHomeController controller) {
        this.controller = controller;
    }

    @FXML
    public void initialize() {
        lblInicio.setText(controller.mensagemInicial());
    }
}
