
package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.CadastroDiscenteController;
import com.ssqm.portal.controller.controllers.tae.CadastroDiscenteController.DiscenteRow;
import com.ssqm.portal.controller.navigation.parameters.EditarDiscenteNav;
import com.ssqm.portal.view.navigation.loaders.ViewControllerParametrizado;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class CadastroDiscenteView
        implements ViewControllerParametrizado<EditarDiscenteNav> {

    private final CadastroDiscenteController controller;

    @FXML private TextField txtCpf;
    @FXML private TextField txtMatricula;
    @FXML private TextField txtNome;
    @FXML private TextField txtEmail;
    @FXML private PasswordField txtSenha;

    @FXML private Button btnCadastrar;
    @FXML private Button btnRemover;
    @FXML private Button btnVoltar;

    @FXML private TableView<DiscenteRow> tabelaDiscentes;

    @FXML private TableColumn<DiscenteRow, String> colMatricula;
    @FXML private TableColumn<DiscenteRow, String> colNome;
    @FXML private TableColumn<DiscenteRow, String> colEmail;

    public CadastroDiscenteView(CadastroDiscenteController controller) {
        this.controller = controller;
    }

    @Override
    public CadastroDiscenteController controladorParametrizado() {
        return controller;
    }

    @FXML
    public void initialize() {
        configurarTabela();
        atualizarTabela();
    }

    private void configurarTabela() {
        colMatricula.setCellValueFactory(
                new PropertyValueFactory<>("matricula"));

        colNome.setCellValueFactory(
                new PropertyValueFactory<>("nome"));

        colEmail.setCellValueFactory(
                new PropertyValueFactory<>("email"));

        tabelaDiscentes.getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, anterior, atual) -> {
                    btnRemover.setDisable(atual == null);
                });

        btnRemover.setDisable(true);
    }

    private void atualizarTabela() {
        tabelaDiscentes.setItems(
                FXCollections.observableArrayList(
                        controller.listarDiscentes()));
    }

    @FXML
    public void onCadastrarButtonClick() {
        boolean sucesso = controller.cadastrarDiscente(
                txtCpf.getText(),
                txtMatricula.getText()
        );

        if (sucesso) {
            limparFormulario();
            atualizarTabela();
        }
    }

    @FXML
    public void onRemoverButtonClick() {
        DiscenteRow selecionado =
                tabelaDiscentes.getSelectionModel().getSelectedItem();

        if (selecionado == null) {
            return;
        }

        if (controller.inativarDiscente(selecionado)) {
            atualizarTabela();
        }
    }

    @FXML
    public void onVoltarClick() {
        controller.voltar();
    }

    private void limparFormulario() {
        txtCpf.clear();
        txtMatricula.clear();
        txtNome.clear();
        txtEmail.clear();
        txtSenha.clear();
    }
}
