package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.CriarTurmaController;
import com.ssqm.portal.controller.controllers.tae.CriarTurmaController.DisciplinaItem;
import com.ssqm.portal.controller.controllers.tae.OfertaTurmasController.TurmaRow;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class CriarTurmaView {

    private final CriarTurmaController controller;

    @FXML private Button btnVoltar;
    @FXML private ComboBox<DisciplinaItem> cbCodigoDisciplina;
    @FXML private TextField txtCodigoTurma;
    @FXML private TextField txtSemestre;
    @FXML private TextField txtHorario;
    @FXML private TextField txtVagas;
    @FXML private Button btnCadastrar;
    @FXML private Button btnRemover;
    @FXML private Label lblNomeDisciplina;

    @FXML private TableView<TurmaRow> tabelaTurmas;
    @FXML private TableColumn<TurmaRow, String> colCodigoTurma;
    @FXML private TableColumn<TurmaRow, String> colCodigoDisciplina;
    @FXML private TableColumn<TurmaRow, String> colSemestre;
    @FXML private TableColumn<TurmaRow, String> colHorario;
    @FXML private TableColumn<TurmaRow, String> colVagas;

    public CriarTurmaView(CriarTurmaController controller) {
        this.controller = controller;
    }

    @FXML
    public void initialize() {
        colCodigoTurma.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().codigoTurma()));
        colCodigoDisciplina.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().codigoDisciplina()));
        colSemestre.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().semestre()));
        colHorario.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().horario()));
        colVagas.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().vagas()));

        cbCodigoDisciplina.setItems(FXCollections.observableArrayList(controller.listarDisciplinasAtivas()));
        cbCodigoDisciplina.valueProperty().addListener((obs, antigo, novo) -> {
            if (novo != null) {
                lblNomeDisciplina.setText("Disciplina selecionada: " + novo.nome());
            } else {
                lblNomeDisciplina.setText("Selecione o código de uma disciplina cadastrada.");
            }
        });

        if (!cbCodigoDisciplina.getItems().isEmpty()) {
            cbCodigoDisciplina.getSelectionModel().selectFirst();
        }

        carregarTabela();
    }

    @FXML
    public void onCadastrarClick() {
        boolean sucesso = controller.criarTurma(
                cbCodigoDisciplina.getValue(),
                txtCodigoTurma.getText(),
                txtSemestre.getText(),
                txtHorario.getText(),
                txtVagas.getText());

        if (sucesso) {
            limparFormulario();
            carregarTabela();
        }
    }

    @FXML
    public void onRemoverClick() {
        TurmaRow selecionada = tabelaTurmas.getSelectionModel().getSelectedItem();
        if (controller.removerTurma(selecionada)) {
            carregarTabela();
        }
    }

    @FXML
    public void onVoltarClick() {
        controller.voltar();
    }

    private void carregarTabela() {
        tabelaTurmas.setItems(FXCollections.observableArrayList(controller.listarTurmasAtivas()));
    }

    private void limparFormulario() {
        txtCodigoTurma.clear();
        txtSemestre.clear();
        txtHorario.clear();
        txtVagas.clear();
    }
}