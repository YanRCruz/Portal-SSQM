package com.ssqm.portal.controller;

import com.ssqm.portal.util.GerenciadorCenas;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class LoginController {
    @FXML
    private Label welcomeText;

    @FXML
    private void onDashBoardButtonClick() {
        GerenciadorCenas gerenciador = GerenciadorCenas.getGerenciadorUnico();
        gerenciador.irParaTela("dashboard-view", "Dashboard");
    }

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    public void initialize() {

    }
}
