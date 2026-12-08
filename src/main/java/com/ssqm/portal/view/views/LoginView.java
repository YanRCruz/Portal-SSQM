package com.ssqm.portal.view.views;

import com.ssqm.portal.controller.controllers.LoginController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginView {

    private final LoginController controller;

    @FXML private TextField txfIdentificador;
    @FXML private PasswordField pwfSenha;

    public LoginView(LoginController controller) {
        this.controller = controller;
    }

    @FXML
    public void initialize() {
    }

    @FXML
    void OnEntrarButtonClick(ActionEvent event) {
        char[] senha = pwfSenha.getText().toCharArray();
        controller.fazerLogin(txfIdentificador.getText(), senha);
        pwfSenha.clear();
    }

    @FXML
    void OnEsqueciSenhaClick(ActionEvent event) {
        controller.esqueciMinhaSenha();
    }
}
