package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.GestaoCursosController;
import com.ssqm.portal.controller.controllers.tae.GestaoCursosController.DisciplinaRow;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class GestaoCursosView {

    private final GestaoCursosController controller;

    @FXML private Button btnCadastrarDisciplina;
    @FXML private TextField txtBuscaDisciplina;
    @FXML private Button btnBuscar;
    @FXML private Button btnRemover;

    @FXML private TableView<DisciplinaRow> tabelaDisciplinas;
    @FXML private TableColumn<DisciplinaRow, String> colCodigo;
    @FXML private TableColumn<DisciplinaRow, String> colNome;
    @FXML private TableColumn<DisciplinaRow, String> colCargaHoraria;

    public GestaoCursosView(GestaoCursosController controller) {
        this.controller = controller;
    }

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().codigo()));
        colNome.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().nome()));
        colCargaHoraria.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().cargaHoraria()));

        carregarTabela("");
    }

    @FXML
    public void onCadastrarDisciplinaClick() {
        controller.abrirCadastroDisciplina(() -> carregarTabela(txtBuscaDisciplina.getText()));
    }

    @FXML
    public void onBuscarClick() {
        carregarTabela(txtBuscaDisciplina.getText());
    }

    @FXML
    public void onRemoverClick() {
        DisciplinaRow selecionada = tabelaDisciplinas.getSelectionModel().getSelectedItem();
        if (controller.removerDisciplina(selecionada)) {
            carregarTabela(txtBuscaDisciplina.getText());
        }
    }

    private void carregarTabela(String filtro) {
        tabelaDisciplinas.setItems(FXCollections.observableArrayList(controller.listarDisciplinas(filtro)));
    }
}