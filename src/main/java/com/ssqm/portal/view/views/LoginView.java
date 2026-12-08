package com.ssqm.portal.view.views;

import org.kordamp.ikonli.javafx.FontIcon;

import com.ssqm.portal.controller.controllers.LoginController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginView {

    @FXML
    private TextField txtUsuario;
    @FXML
    private PasswordField txtSenhaOculta;
    @FXML
    private TextField txtSenhaVisivel;
    @FXML
    private FontIcon iconeOlhoSenha;

    private boolean senhaVisivel = false;

    @FXML
    public void initialize() {
        txtSenhaVisivel.textProperty().bindBidirectional(txtSenhaOculta.textProperty());
    }

    @FXML
    private void onAlternarSenhaClick(ActionEvent event) {
        senhaVisivel = !senhaVisivel;

        txtSenhaVisivel.setVisible(senhaVisivel);
        txtSenhaVisivel.setManaged(senhaVisivel);

        txtSenhaOculta.setVisible(!senhaVisivel);
        txtSenhaOculta.setManaged(!senhaVisivel);

        if (senhaVisivel) {
            iconeOlhoSenha.setIconLiteral("fas-eye-slash");
            txtSenhaVisivel.requestFocus();
            txtSenhaVisivel.positionCaret(txtSenhaVisivel.getText().length());
        } else {
            iconeOlhoSenha.setIconLiteral("fas-eye");
            txtSenhaOculta.requestFocus();
            txtSenhaOculta.positionCaret(txtSenhaOculta.getText().length());
        }
    }

    private final LoginController controller;

    @FXML
    private Label welcomeText;

    public LoginView(LoginController controller) {
        this.controller = controller;
    }
    @FXML
    void OnEntrarButtonClick(ActionEvent event) {
        String usuario = txtUsuario.getText();
        char[] senha = txtSenhaOculta.getText().toCharArray();
        controller.fazerLogin(usuario, senha);
        txtSenhaOculta.clear();
    }
}
