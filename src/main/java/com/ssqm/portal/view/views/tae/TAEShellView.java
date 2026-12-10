package com.ssqm.portal.view.views.tae;

import java.util.List;

import com.ssqm.portal.controller.controllers.tae.TAEShellController;
import com.ssqm.portal.view.navigation.RegistradorBorderPaneSubTelas;
import com.ssqm.portal.view.views.ShellView;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class TAEShellView extends ShellView {

    private final TAEShellController controller;

    @FXML
    private BorderPane bpaneShellTAE;

    @FXML
    private VBox vboxMenu;

    @FXML
    private TextField txtBuscarMenu;

    @FXML
    private Button btnPerfil;

    @FXML
    private Button btnCalendarioAcademico;

    @FXML
    private Button btnGestaoCursos;

    @FXML
    private Button btnGestaoDiscentes;

    @FXML
    private Button btnGestaoDocentes;

    @FXML
    private Button btnGestaoTAEs;

    @FXML
    private Button btnOfertaTurmas;

    @FXML
    private Button btnProtocolos;

    @FXML
    private Button btnRelatorios;

    @FXML
    private Button btnSair;

    public TAEShellView(TAEShellController controller, RegistradorBorderPaneSubTelas registrador) {
        super(registrador);
        this.controller = controller;
    }

    @FXML
    public void initialize() {
        configurarShell(bpaneShellTAE, List.of(
                btnPerfil,
                btnCalendarioAcademico,
                btnGestaoCursos,
                btnGestaoDiscentes,
                btnGestaoDocentes,
                btnGestaoTAEs,
                btnOfertaTurmas,
                btnProtocolos,
                btnRelatorios,
                btnSair
        ));

        vboxMenu.prefWidthProperty().bind(bpaneShellTAE.widthProperty().multiply(0.26));
        selecionarBotaoMenu(btnPerfil);
        controller.telaInicial();
    }

    @FXML
    void OnPerfilButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnPerfil)) {
            controller.acessarPerfil();
        }
    }

    @FXML
    void OnCalendarioAcademicoButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnCalendarioAcademico)) {
            controller.acessarCalendarioAcademico();
        }
    }

    @FXML
    void OnGestaoCursosButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnGestaoCursos)) {
            controller.acessarGestaoCursos();
        }
    }

    @FXML
    void OnGestaoDiscentesButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnGestaoDiscentes)) {
            controller.acessarGestaoDiscentes();
        }
    }

    @FXML
    void OnGestaoDocentesButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnGestaoDocentes)) {
            controller.acessarGestaoDocentes();
        }
    }

    @FXML
    void OnGestaoTAEsButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnGestaoTAEs)) {
            controller.acessarGestaoTAEs();
        }
    }

    @FXML
    void OnOfertaTurmasButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnOfertaTurmas)) {
            controller.acessarOfertaTurmas();
        }
    }

    @FXML
    void OnProtocolosButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnProtocolos)) {
            controller.acessarProtocolos();
        }
    }

    @FXML
    void OnRelatoriosButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnRelatorios)) {
            controller.acessarRelatorios();
        }
    }

    @FXML
    void OnSairButtonClick(ActionEvent event) {
        controller.voltar();
    }
}
