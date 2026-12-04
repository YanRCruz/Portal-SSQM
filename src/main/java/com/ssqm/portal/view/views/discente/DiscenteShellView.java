package com.ssqm.portal.view.views.discente;

import com.ssqm.portal.controller.controllers.discente.DiscenteShellController;
import com.ssqm.portal.view.navigation.RegistradorBorderPaneSubTelas;
import com.ssqm.portal.view.views.ShellView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;

import java.util.List;

public class DiscenteShellView extends ShellView {
    private final DiscenteShellController controller;

    @FXML
    private Button btnHome;
    @FXML
    private Button btnBoletim;
    @FXML
    private Button btnHorarios;
    @FXML
    private Button btnHistorico;
    @FXML
    private Button btnMatricula;
    @FXML
    private Button btnProtocolos;
    @FXML 
    private Button btnSair;
    @FXML 
    private Button btnPerfil;

    @FXML
    private BorderPane bpaneShellDiscente;

    public DiscenteShellView(DiscenteShellController controller, RegistradorBorderPaneSubTelas registrador) {
        super(registrador);
        this.controller = controller;
    }

    @FXML
    public void OnSairButtonClick(ActionEvent event) {
        if(selecionarBotaoMenu(btnSair)){ 
        controller.voltar(); 
    }
    }

    @FXML 
    public void OnProtocolosButtonClick(ActionEvent event){
        if(selecionarBotaoMenu(btnProtocolos)) {
            controller.acessarProtocolos();
        }
    }

    @FXML
    public void OnHomeButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnHome)) {
            controller.irParaHome();
        }
    }

    @FXML
    public void OnBoletimButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnBoletim)) {
            controller.acessarBoletim();
        }
    }

    @FXML
    public void OnHorariosButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnHorarios)) {
             controller.acessarHorarios();
        }
    }

    @FXML
    public void OnHistoricoButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnHistorico)) {
            controller.acessarHistorico();
        }
    }

    @FXML
    public void OnMatriculaButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnMatricula)) {
            controller.acessarMatricula();
        }
    }
    @FXML 
    public void OnPerfilButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnPerfil)){
            controller.acessarPerfil();
        }
    }

    @FXML
    private void initialize() {
        configurarShell(bpaneShellDiscente, List.of(btnHome, btnBoletim, btnHorarios, btnHistorico, btnMatricula,btnSair,btnPerfil));
        selecionarBotaoMenu(btnHome);
        controller.telaInicial();
    }
}