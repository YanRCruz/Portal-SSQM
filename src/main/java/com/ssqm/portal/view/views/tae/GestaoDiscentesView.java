package com.ssqm.portal.view.views.tae;

import java.util.List;

import com.ssqm.portal.controller.controllers.tae.GestaoDiscentesController;
import com.ssqm.portal.controller.controllers.tae.GestaoDiscentesController.DiscenteResumo;

import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class GestaoDiscentesView {

    @FXML private TextField txtBuscaMatricula;
    @FXML private Button btnCadastrarDiscente;
    @FXML private Button btnBuscar;
    @FXML private Button btnRemover;

    @FXML private TableView<DiscenteResumo> tabelaDiscentes;
    @FXML private TableColumn<DiscenteResumo, String> colMatricula;
    @FXML private TableColumn<DiscenteResumo, String> colNome;
    @FXML private TableColumn<DiscenteResumo, String> colEmail;

    private final GestaoDiscentesController controller;

    public GestaoDiscentesView(GestaoDiscentesController controller) {
        this.controller = controller;
    }

    @FXML
    public void initialize() {
        colMatricula.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().matricula()));
        colNome.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().nome()));
        colEmail.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().email()));

        btnRemover.disableProperty().bind(
                tabelaDiscentes.getSelectionModel().selectedItemProperty().isNull());

        txtBuscaMatricula.setOnAction(e -> onBuscarClick()); // Enter também busca

        carregarTabela(controller.listarTodos());
    }

    @FXML
    private void onBuscarClick() {
        carregarTabela(controller.buscar(txtBuscaMatricula.getText()));
    }

    @FXML
    private void onCadastrarDiscenteClick() {
    controller.abrirCadastro();
    onBuscarClick();
    }

    @FXML
    private void onRemoverClick() {
        DiscenteResumo selecionado = tabelaDiscentes.getSelectionModel().getSelectedItem();
        if (selecionado == null) return;

        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION,
                "Remover " + selecionado.nome() + "? O vínculo será trancado e poderá ser reativado.",
                ButtonType.YES, ButtonType.NO);
        confirmacao.setHeaderText(null);

        if (confirmacao.showAndWait().orElse(ButtonType.NO) == ButtonType.YES) {
            try {
                controller.remover(selecionado);
                onBuscarClick(); // mantém o filtro atual
            } catch (RuntimeException e) {
                Alert erro = new Alert(Alert.AlertType.ERROR, e.getMessage());
                erro.setHeaderText(null);
                erro.showAndWait();
            }
        }
    }

    private void carregarTabela(List<DiscenteResumo> lista) {
        tabelaDiscentes.setItems(FXCollections.observableArrayList(lista));
    }
}