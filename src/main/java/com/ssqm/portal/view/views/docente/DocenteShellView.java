package com.ssqm.portal.view.views.docente;

import java.util.List;

import com.ssqm.portal.controller.controllers.docente.DocenteShellController;
import com.ssqm.portal.view.navigation.RegistradorBorderPaneSubTelas;
import com.ssqm.portal.view.views.ShellView;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;

public class DocenteShellView extends ShellView {
    private final DocenteShellController controller;

    @FXML
    private Button btnHome;
    // @FXML
    // private Button avisos;
    @FXML
    private Button btnConteudo;
    @FXML
    private Button btnLancamentoFreq;
    @FXML
    private Button btnLancamentoNotas;
    @FXML
    private Button btnTurmas;
    @FXML
    private Button btnSair;

    @FXML
    private BorderPane bpaneShellDocente;

    public DocenteShellView(DocenteShellController controller, RegistradorBorderPaneSubTelas registrador) {
        super(registrador);
        this.controller = controller;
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
            controller.abrirLançamentoNotas();
        }
    }

    @FXML
    public void OnLancamentoFreqButtonClick() {
        if (selecionarBotaoMenu(btnLancamentoFreq)) {
            controller.abrirLançamentoFreq();
        }
    }

    @FXML
    public void OnConteudoButtonClick() {
        if (selecionarBotaoMenu(btnConteudo)) {
            controller.irParaConteudo();
        }
    }

    @FXML
    private void initialize() {
        configurarShell(bpaneShellDocente,
                List.of(btnHome, btnTurmas, btnLancamentoNotas, btnLancamentoFreq, btnConteudo, btnSair));
        selecionarBotaoMenu(btnHome);
        controller.telaInicial();
    }

}
