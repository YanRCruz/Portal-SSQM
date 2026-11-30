package com.ssqm.portal.view.views.discente;

import com.ssqm.portal.controller.controllers.discente.DiscenteShellController;
import com.ssqm.portal.view.navigation.RegistradorBorderPaneSubTelas;
import com.ssqm.portal.view.views.ShellView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.Button;
 
import java.util.List;

public class DiscenteShellView extends ShellView {
    private final DiscenteShellController controller;

    @FXML private Button btnHome;
    @FXML private Button btnBoletim;
    @FXML private Button btnCancelarProfs;
    @FXML private Button btnLancar;   

    @FXML
    private BorderPane bpaneShellDiscente;

    public DiscenteShellView(DiscenteShellController controller, RegistradorBorderPaneSubTelas registrador) {
        super(registrador);
        this.controller = controller;
    }

    @FXML
    public void OnSairButtonClick(ActionEvent event) {
        controller.voltar();
    }

    @FXML
    public void OnBoletimButtonClick(ActionEvent event) {
        if(selecionarBotaoMenu(btnBoletim)) {controller.acessarBoletim();}
    }

    @FXML
    public void OnHomeButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnHome)){controller.irParaHome();}
    }

    @FXML
    public void OnCancelarProfsBurronClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnCancelarProfs)){controller.cancelarMatriculaProf(); }
    }

    @FXML
    public void OnLancarButtonClick(ActionEvent event) {
        
        if (selecionarBotaoMenu(btnLancar)){ controller.lancarNotas();}
    }

    @FXML
    private void initialize() {
        configurarShell(bpaneShellDiscente, List.of(btnHome, btnBoletim, btnCancelarProfs, btnLancar));
        selecionarBotaoMenu(btnHome);
        controller.telaInicial();
    }
}
