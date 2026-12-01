package com.ssqm.portal.view.views;

import com.ssqm.portal.controller.controllers.SelecionarPerfilController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Button;
import java.util.Set;
import java.util.HashSet;

public class SelecionarPerfilView {

    private final SelecionarPerfilController controller;
    private final Set<Button> botoesSelecionados = new HashSet<>();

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

    @FXML
    private void onPerfilButtonClick(ActionEvent event) {
        Button botaoClicado = (Button) event.getSource();

        if (botoesSelecionados.contains(botaoClicado)) {
            botaoClicado.setStyle("-fx-background-color: #F0F0EB;");
            botoesSelecionados.remove(botaoClicado);
        } else {
            botaoClicado.setStyle("-fx-background-color:  dodgerblue;");
            botoesSelecionados.add(botaoClicado);
        }
    }

}