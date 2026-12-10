
package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.GestaoDiscentesController;
import com.ssqm.portal.controller.controllers.tae.GestaoDiscentesController.DiscenteRow;

import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class GestaoDiscentesView {

    private final GestaoDiscentesController controller;

    @FXML private TextField txtBuscaMatricula;

    @FXML private Button btnCadastrarDiscente;
    @FXML private Button btnBuscar;
    @FXML private Button btnRemover;

    @FXML private TableView<DiscenteRow> tabelaDiscentes;
    @FXML private TableColumn<DiscenteRow, String> colMatricula;
    @FXML private TableColumn<DiscenteRow, String> colNome;
    @FXML private TableColumn<DiscenteRow, String> colEmail;

    public GestaoDiscentesView(GestaoDiscentesController controller) {
        this.controller = controller;
    }

    @FXML
    public void initialize() {

        configurarColunas();
        configurarBotoes();

        carregarTabela("");
    }

    private void configurarColunas() {

        colMatricula.setCellValueFactory(
                celula -> new ReadOnlyStringWrapper(
                        celula.getValue().matricula()));

        colNome.setCellValueFactory(
                celula -> new ReadOnlyStringWrapper(
                        celula.getValue().nome()));

        colEmail.setCellValueFactory(
                celula -> new ReadOnlyStringWrapper(
                        celula.getValue().email()));
    }

    private void configurarBotoes() {

        btnRemover.disableProperty().bind(
                tabelaDiscentes.getSelectionModel()
                        .selectedItemProperty().isNull());

        btnBuscar.setOnAction(event -> onBuscarClick());

        btnRemover.setOnAction(event -> onRemoverClick());

        txtBuscaMatricula.setOnAction(event -> onBuscarClick());
    }

    @FXML
    public void onCadastrarDiscenteButtonClick() {

        controller.abrirCadastroDiscente();

        carregarTabela(txtBuscaMatricula.getText());
    }

    public void onBuscarClick() {
        carregarTabela(txtBuscaMatricula.getText());
    }

    public void onRemoverClick() {

        DiscenteRow selecionado =
                tabelaDiscentes.getSelectionModel().getSelectedItem();

        if (controller.trancarDiscente(selecionado)) {
            carregarTabela(txtBuscaMatricula.getText());
        }
    }

    private void carregarTabela(String filtro) {

        tabelaDiscentes.setItems(
                FXCollections.observableArrayList(
                        controller.listarDiscentes(filtro)));
    }
}
