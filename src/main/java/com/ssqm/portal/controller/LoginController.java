package com.ssqm.portal.controller;

import com.ssqm.portal.util.GerenciadorTelas;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class LoginController {
    @FXML
    private Label welcomeText;

    @FXML
    private void onDashBoardButtonClick() {
        GerenciadorTelas gerenciador = GerenciadorTelas.getGerenciadorUnico();
        gerenciador.irParaTela("dashboard-view", "Dashboard");
    }

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }


}
