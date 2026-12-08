package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.OfertaTurmasController;
import com.ssqm.portal.controller.controllers.tae.OfertaTurmasController.TurmaRow;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class OfertaTurmasView {

    private final OfertaTurmasController controller;

    @FXML private Button btnCriarTurmas;
    @FXML private TextField txtBuscaTurma;
    @FXML private Button btnBuscar;
    @FXML private Button btnRemover;

    @FXML private TableView<TurmaRow> tabelaTurmas;
    @FXML private TableColumn<TurmaRow, String> colCodigoTurma;
    @FXML private TableColumn<TurmaRow, String> colCodigoDisciplina;
    @FXML private TableColumn<TurmaRow, String> colSemestre;
    @FXML private TableColumn<TurmaRow, String> colHorario;
    @FXML private TableColumn<TurmaRow, String> colVagas;

    public OfertaTurmasView(OfertaTurmasController controller) {
        this.controller = controller;
    }

    @FXML
    public void initialize() {
        colCodigoTurma.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().codigoTurma()));
        colCodigoDisciplina.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().codigoDisciplina()));
        colSemestre.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().semestre()));
        colHorario.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().horario()));
        colVagas.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().vagas()));

        carregarTabela("");
    }

    @FXML
    public void onCriarTurmasClick() {
        controller.abrirCriarTurmas(() -> carregarTabela(txtBuscaTurma.getText()));
    }

    @FXML
    public void onBuscarClick() {
        carregarTabela(txtBuscaTurma.getText());
    }

    @FXML
    public void onRemoverClick() {
        TurmaRow selecionada = tabelaTurmas.getSelectionModel().getSelectedItem();
        if (controller.cancelarTurma(selecionada)) {
            carregarTabela(txtBuscaTurma.getText());
        }
    }

    private void carregarTabela(String filtro) {
        tabelaTurmas.setItems(FXCollections.observableArrayList(controller.listarTurmas(filtro)));
    }
}