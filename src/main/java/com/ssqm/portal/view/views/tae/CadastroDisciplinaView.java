package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.CadastroDisciplinaController;
import com.ssqm.portal.controller.controllers.tae.GestaoCursosController.DisciplinaRow;
import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.parameters.EditarDisciplinaNav;
import com.ssqm.portal.view.navigation.loaders.ViewControllerParametrizado;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class CadastroDisciplinaView implements ViewControllerParametrizado<EditarDisciplinaNav> {

    private final CadastroDisciplinaController controller;

    @FXML private Button btnVoltar;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtNome;
    @FXML private TextField txtCargaHoraria;
    @FXML private Button btnCadastrar;
    @FXML private Button btnRemover;

    @FXML private TableView<DisciplinaRow> tabelaDisciplinas;
    @FXML private TableColumn<DisciplinaRow, String> colCodigo;
    @FXML private TableColumn<DisciplinaRow, String> colNome;
    @FXML private TableColumn<DisciplinaRow, String> colCargaHoraria;

    public CadastroDisciplinaView(CadastroDisciplinaController controller) {
        this.controller = controller;
    }

    @Override
    public CadastroDisciplinaController controladorParametrizado() {
        return controller;
    }

    @FXML
    public void initialize() {
        controller.redefinirEstado();

        colCodigo.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().codigo()));
        colNome.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().nome()));
        colCargaHoraria.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().cargaHoraria()));

        carregarTabela();
    }

    @FXML
    public void onCadastrarClick() {
        boolean sucesso = controller.cadastrarDisciplina(
                txtCodigo.getText(),
                txtNome.getText(),
                txtCargaHoraria.getText());
        if (sucesso) {
            txtCodigo.clear();
            txtNome.clear();
            txtCargaHoraria.clear();
            carregarTabela();
        }
    }

    @FXML
    public void onRemoverClick() {
        DisciplinaRow selecionada = tabelaDisciplinas.getSelectionModel().getSelectedItem();
        if (controller.removerDisciplina(selecionada)) {
            carregarTabela();
        }
    }

    @FXML
    public void onVoltarClick() {
        controller.voltar();
    }

    private void carregarTabela() {
        tabelaDisciplinas.setItems(FXCollections.observableArrayList(controller.listarDisciplinas()));
    }
}
