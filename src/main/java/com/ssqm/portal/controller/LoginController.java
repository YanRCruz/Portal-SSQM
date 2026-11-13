package com.ssqm.portal.controller;

import com.ssqm.portal.util.GerenciadorCenas;
import com.ssqm.portal.util.PastaView;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class LoginController {
    @FXML
    private Label welcomeText;

    @FXML
    private void onDashBoardButtonClick() {
        GerenciadorCenas gerenciador = GerenciadorCenas.getGerenciadorUnico();
        gerenciador.irParaTela(PastaView.DISCENTE, "discente-shell", "Portal-SSQM Alunos");
    }

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    public void initialize() {

    }
}
