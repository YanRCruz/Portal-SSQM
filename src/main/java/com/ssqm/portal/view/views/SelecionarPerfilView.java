package com.ssqm.portal.view.views;

import com.ssqm.portal.controller.controllers.SelecionarPerfilController;
import com.ssqm.portal.model.dto.ContextoAcessoDTO;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;

public class SelecionarPerfilView {

    private final SelecionarPerfilController controller;

    public SelecionarPerfilView(SelecionarPerfilController controller) {
        this.controller = controller;
    }

    @FXML private ComboBox<ContextoAcessoDTO> cbxEscolherPerfil;

    @FXML
    void OnEntrarButtonClick(ActionEvent event) {
        controller.entrar(cbxEscolherPerfil.getValue());
    }

    @FXML
    void onCancelarButtonClick(ActionEvent event) {
        controller.encerrar();
    }

    @FXML
    public void initialize() {
        cbxEscolherPerfil.getItems().setAll(controller.listarContextosDisponiveis());
    }
}
