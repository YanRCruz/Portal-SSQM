package com.ssqm.portal.view.views;

import com.ssqm.portal.controller.controllers.LoginController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class LoginView {
    private final LoginController controller;

    @FXML private Label welcomeText;

    public LoginView(LoginController controller) {
        this.controller = controller;
    }

    @FXML
    public void initialize() {

    }

    @FXML
    void OnEntrarButtonClick(ActionEvent event) {
        controller.fazerLogin();
    }
}
