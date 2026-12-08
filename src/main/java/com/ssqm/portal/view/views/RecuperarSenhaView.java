package com.ssqm.portal.view.views;

import com.ssqm.portal.controller.controllers.RecuperarSenhaController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;

public class RecuperarSenhaView {

    private final RecuperarSenhaController controller;

    @FXML private PasswordField pwfNovaSenha;
    @FXML private PasswordField pwfConfirmacaoSenha;

    public RecuperarSenhaView(RecuperarSenhaController controller) {
        this.controller = controller;
    }

    @FXML
    void OnSalvarButtonClick(ActionEvent event) {
        char[] novaSenha = pwfNovaSenha.getText().toCharArray();
        char[] confirmacao = pwfConfirmacaoSenha.getText().toCharArray();
        controller.redefinirSenhaObrigatoria(novaSenha, confirmacao);
        pwfNovaSenha.clear();
        pwfConfirmacaoSenha.clear();
    }

    @FXML
    void OnCancelarButtonClick(ActionEvent event) {
        controller.cancelar();
    }
}
