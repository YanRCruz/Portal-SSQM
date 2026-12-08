package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.CadastroDocenteController;
import com.ssqm.portal.controller.controllers.tae.CadastroDocenteController.DepartamentoItem;
import com.ssqm.portal.controller.controllers.tae.GestaoDocentesController.DocenteRow;
import com.ssqm.portal.controller.navigation.parameters.EditarDocenteNav;
import com.ssqm.portal.model.enums.Titulacao;
import com.ssqm.portal.model.enums.VinculoDocente;
import com.ssqm.portal.view.navigation.loaders.ViewControllerParametrizado;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class CadastroDocenteView implements ViewControllerParametrizado<EditarDocenteNav> {

    private final CadastroDocenteController controller;

    @FXML private Button btnVoltar;
    @FXML private TextField txtCpf;
    @FXML private TextField txtSiape;
    @FXML private TextField txtNome;
    @FXML private TextField txtEmail;
    @FXML private PasswordField txtSenha;
    @FXML private ComboBox<DepartamentoItem> cbDepartamento;
    @FXML private ComboBox<VinculoDocente> cbVinculo;
    @FXML private ComboBox<Titulacao> cbTitulacao;
    @FXML private Button btnCadastrar;
    @FXML private Button btnRemover;

    @FXML private TableView<DocenteRow> tabelaDocentes;
    @FXML private TableColumn<DocenteRow, String> colSiape;
    @FXML private TableColumn<DocenteRow, String> colNome;
    @FXML private TableColumn<DocenteRow, String> colEmail;

    public CadastroDocenteView(CadastroDocenteController controller) {
        this.controller = controller;
    }

    @Override
    public CadastroDocenteController controladorParametrizado() {
        return controller;
    }

    @FXML
    public void initialize() {
        controller.redefinirEstado();

        colSiape.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().siape()));
        colNome.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().nome()));
        colEmail.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().email()));

        cbDepartamento.setItems(FXCollections.observableArrayList(controller.listarDepartamentosAtivos()));
        if (!cbDepartamento.getItems().isEmpty()) {
            cbDepartamento.getSelectionModel().selectFirst();
        }

        cbVinculo.setItems(FXCollections.observableArrayList(VinculoDocente.values()));
        cbVinculo.getSelectionModel().selectFirst();

        cbTitulacao.setItems(FXCollections.observableArrayList(Titulacao.values()));
        cbTitulacao.getSelectionModel().selectFirst();

        carregarTabela();
    }

    @FXML
    public void onCadastrarClick() {
        boolean sucesso = controller.cadastrarDocente(
                txtCpf.getText(),
                txtSiape.getText(),
                txtNome.getText(),
                txtEmail.getText(),
                txtSenha.getText(),
                cbDepartamento.getValue(),
                cbVinculo.getValue(),
                cbTitulacao.getValue());

        if (sucesso) {
            limparFormulario();
            carregarTabela();
        }
    }

    @FXML
    public void onRemoverClick() {
        DocenteRow selecionado = tabelaDocentes.getSelectionModel().getSelectedItem();
        if (controller.removerDocente(selecionado)) {
            carregarTabela();
        }
    }

    @FXML
    public void onVoltarClick() {
        controller.voltar();
    }

    private void carregarTabela() {
        tabelaDocentes.setItems(FXCollections.observableArrayList(controller.listarDocentes()));
    }

    private void limparFormulario() {
        txtCpf.clear();
        txtSiape.clear();
        txtNome.clear();
        txtEmail.clear();
        txtSenha.clear();
    }
}
