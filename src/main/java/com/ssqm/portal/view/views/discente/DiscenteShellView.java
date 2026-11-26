package com.ssqm.portal.view.views.discente;

import com.ssqm.portal.controller.controllers.discente.DiscenteShellController;
import com.ssqm.portal.view.navigation.RegistradorBorderPaneSubTelas;
import com.ssqm.portal.view.views.ShellView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.layout.BorderPane;


public class DiscenteShellView extends ShellView {
    private final DiscenteShellController controller;
    private final RegistradorBorderPaneSubTelas registrador;

    @FXML private BorderPane bpaneShellDiscente;

    public DiscenteShellView(DiscenteShellController controller, RegistradorBorderPaneSubTelas registrador) {
        this.controller = controller;
        this.registrador = registrador;
    }

    @FXML
    public void OnSairButtonClick(ActionEvent event) {
        controller.voltar();
    }

    @FXML
    public void OnBoletimButtonClick(ActionEvent event) {
        controller.acessarBoletim();
    }

    @FXML
    public void OnHomeButtonClick(ActionEvent event) {
        controller.irParaHome();
    }

    @FXML
    public void OnCancelarProfsBurronClick(ActionEvent event) {
        controller.cancelarMatriculaProf();
    }

    @FXML
    public void OnLancarButtonClick(ActionEvent event) {
        controller.lancarNotas();
    }

    @FXML
    private void initialize() {
        registrador.registrarBorderPane(bpaneShellDiscente);
        controller.telaInicial();
    }
}
