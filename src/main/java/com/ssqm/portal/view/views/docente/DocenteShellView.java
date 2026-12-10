package com.ssqm.portal.view.views.docente;

import java.util.List;

import com.ssqm.portal.controller.controllers.docente.DocenteShellController;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;
import com.ssqm.portal.view.navigation.RegistradorBorderPaneSubTelas;
import com.ssqm.portal.view.views.ShellView;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;

public class DocenteShellView extends ShellView {
    private final DocenteShellController controller;

    @FXML private Button btnHome, btnConteudo, btnLancamentoFreq, btnLancamentoNotas,btnAvisos,btnPerfil;
    // @FXML
    // private Button avisos;
    @FXML private Button btnTurmas, btnSair;
    @FXML private BorderPane bpaneShellDocente;

    public DocenteShellView(DocenteShellController controller, RegistradorBorderPaneSubTelas registrador) {
        super(registrador);
        this.controller = controller;
    }
    @FXML 
    public void OnPerfilButtonClick(ActionEvent event){
        if(selecionarBotaoMenu(btnPerfil)){
            controller.irParaPerfilDocente();
        }
    }

    @FXML
    public void OnSairButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnSair)) {
            controller.voltar();
        }
    }

    @FXML
    public void OnHomeButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnHome)) {
            controller.irParaHome();
        }
    }

    @FXML
    public void OnTurmasButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnTurmas)) {
            controller.irParaTurmas();
        }
    }

    @FXML
    public void OnLancamentoNotasButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnLancamentoNotas)) {
            controller.abrirLancamentoNotas();
        }
    }

    @FXML
    public void OnLancamentoFreqButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnLancamentoFreq)) {
            controller.abrirLancamentoFreq();
        }
    }

    @FXML
    public void OnConteudoButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnConteudo)) {
            controller.irParaConteudo();
        }
    }
    @FXML
    public void OnAvisosButtonClick(ActionEvent event){
        if(selecionarBotaoMenu(btnAvisos)){
            controller.irParaAvisos();
        }
    }

    @FXML
    private void initialize() {
        configurarShell(bpaneShellDocente,
                List.of(btnHome, btnTurmas, btnLancamentoNotas, btnLancamentoFreq, btnConteudo,btnAvisos ,btnSair));
        selecionarBotaoMenu(btnHome);
        controller.telaInicial();
    }

}
