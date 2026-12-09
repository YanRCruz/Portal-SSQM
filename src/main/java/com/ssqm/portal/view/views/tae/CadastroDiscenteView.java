package com.ssqm.portal.view.views.tae;

import java.util.List;

import com.ssqm.portal.controller.controllers.tae.CadastroDiscenteController;
import com.ssqm.portal.controller.controllers.tae.CadastroDiscenteController.DiscenteLinha;
import com.ssqm.portal.controller.navigation.parameters.EditarDiscenteNav;
import com.ssqm.portal.view.navigation.loaders.ViewControllerParametrizado;

import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class CadastroDiscenteView implements ViewControllerParametrizado<EditarDiscenteNav> {

    @FXML private Button btnVoltar;
    @FXML private TextField txtMatricula;
    @FXML private TextField txtNome;
    @FXML private TextField txtEmail;
    @FXML private PasswordField txtSenha;
    @FXML private Button btnCadastrar;
    @FXML private Button btnRemover;

    @FXML private TableView<DiscenteLinha> tabelaDiscentes;
    @FXML private TableColumn<DiscenteLinha, String> colMatricula;
    @FXML private TableColumn<DiscenteLinha, String> colNome;
    @FXML private TableColumn<DiscenteLinha, String> colEmail;

    private final CadastroDiscenteController controller;

    public CadastroDiscenteView(CadastroDiscenteController controller) {
        this.controller = controller;
    }

    @Override
    public CadastroDiscenteController controladorParametrizado() {
        return controller;
    }

    @FXML
    public void initialize() {
        controller.redefinirEstado();

        colMatricula.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().matricula()));
        colNome.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().nome()));
        colEmail.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().email()));

        btnRemover.disableProperty().bind(
                tabelaDiscentes.getSelectionModel().selectedItemProperty().isNull());

        limparCampos();
        carregarTabela(controller.listar());
    }

    @FXML
    private void onCadastrarClick() {
        try {
            controller.cadastrar(
                    txtMatricula.getText(),
                    txtNome.getText(),
                    txtEmail.getText(),
                    txtSenha.getText().toCharArray());
            limparCampos();
            carregarTabela(controller.listar());
        } catch (RuntimeException e) {
            mostrarErro(e.getMessage());
        }
    }

    @FXML
    private void onRemoverClick() {
        DiscenteLinha selecionado = tabelaDiscentes.getSelectionModel().getSelectedItem();
        if (selecionado == null) return;

        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION,
                "Remover " + selecionado.nome() + "? O vínculo será trancado e poderá ser reativado.",
                ButtonType.YES, ButtonType.NO);
        confirmacao.setHeaderText(null);

        if (confirmacao.showAndWait().orElse(ButtonType.NO) == ButtonType.YES) {
            try {
                controller.remover(selecionado);
                carregarTabela(controller.listar());
            } catch (RuntimeException e) {
                mostrarErro(e.getMessage());
            }
        }
    }

    @FXML
    private void onVoltarClick() {
        controller.voltar();
    }

    private void carregarTabela(List<DiscenteLinha> lista) {
        tabelaDiscentes.setItems(FXCollections.observableArrayList(lista));
    }

    private void limparCampos() {
        txtMatricula.clear();
        txtNome.clear();
        txtEmail.clear();
        txtSenha.clear();
    }

    private void mostrarErro(String mensagem) {
        Alert erro = new Alert(Alert.AlertType.ERROR, mensagem);
        erro.setHeaderText(null);
        erro.showAndWait();
    }
}