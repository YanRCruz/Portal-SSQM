package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.GestaoDocentesController;
import com.ssqm.portal.controller.controllers.tae.GestaoDocentesController.DocenteRow;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class GestaoDocentesView {

    private final GestaoDocentesController controller;

    @FXML
    private Button btnCadastrarDocente;

    @FXML
    private TextField txtBuscaSiape;

    @FXML
    private Button btnBuscar;

    @FXML
    private Button btnRemover;

    @FXML
    private TableView<DocenteRow> tabelaDocentes;

    @FXML
    private TableColumn<DocenteRow, String> colSiape;

    @FXML
    private TableColumn<DocenteRow, String> colNome;

    @FXML
    private TableColumn<DocenteRow, String> colEmail;

    public GestaoDocentesView(GestaoDocentesController controller) {
        this.controller = controller;
    }

    @FXML
    public void initialize() {
        colSiape.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().siape()));
        colNome.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().nome()));
        colEmail.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().email()));

        carregarTabela("");
    }

    @FXML
    public void onCadastrarDocenteClick() {
        controller.abrirCadastroDocente(() -> carregarTabela(txtBuscaSiape.getText()));
    }

    @FXML
    public void onBuscarClick() {
        carregarTabela(txtBuscaSiape.getText());
    }

    @FXML
    public void onRemoverClick() {
        DocenteRow selecionado = tabelaDocentes.getSelectionModel().getSelectedItem();
        if (controller.removerDocente(selecionado)) {
            carregarTabela(txtBuscaSiape.getText());
        }
    }

    private void carregarTabela(String filtro) {
        tabelaDocentes.setItems(FXCollections.observableArrayList(controller.listarDocentes(filtro)));
    }
}