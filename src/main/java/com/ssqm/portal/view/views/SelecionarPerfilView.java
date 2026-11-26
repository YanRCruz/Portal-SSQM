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

    @FXML private ComboBox<String> cbxEscolherPerfil;

    @FXML
    void OnEntrarButtonClick(ActionEvent event) {
        if (cbxEscolherPerfil.getValue() == null) {
            controller.alertarAusenciaPreenchimento();
            return;
        }

        if (cbxEscolherPerfil.getValue().equals("Samantha - Discente")) {
            controller.entrarDiscente();
        } else {
            controller.informarIndisponibilidade();
        }
    }

    @FXML
    void onCancelarButtonClick(ActionEvent event) {
        controller.encerrar();
    }

    @FXML
    public void initialize() {
        cbxEscolherPerfil.getItems().addAll("Samantha - Discente", "Samantha - Docente", "Samantha - TAE");
    }
}