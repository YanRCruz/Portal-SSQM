package com.ssqm.portal.view.views.docente;

import com.ssqm.portal.controller.controllers.docente.LancamentoNotasController;
import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.parameters.LancamentoNotasNav;
import com.ssqm.portal.view.navigation.loaders.ViewControllerParametrizado;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.util.StringConverter;
import javafx.util.Callback;
import javafx.event.EventHandler;
import javafx.beans.value.ObservableValue;
import javafx.util.converter.DefaultStringConverter;
import javafx.util.converter.DoubleStringConverter;

import java.util.Arrays;
import java.util.List;

public class LancamentoNotasView implements ViewControllerParametrizado<LancamentoNotasNav> {
    private final LancamentoNotasController controller;

    @FXML private Button btnCancelar;
    @FXML private Button btnLancar1, btnLancar2, btnLancar3;

    @FXML private TableView<Object[]> tblNotas1, tblNotas2, tblNotas3;

    @FXML private TableColumn<Object[], String> col1Aluno;
    @FXML private TableColumn<Object[], Double> col1Nota1, col1Nota2, col1Nota3;

    public LancamentoNotasView(LancamentoNotasController controller) {
        this.controller = controller;
    }

    @FXML
    public void OnCancelarButtonClick() {
        controller.avisarErroPapel();
    }

    @FXML
    public void OnLancarButtonClick() {
        if (temAlteracao()) {
            controller.avisarDesvioFuncao();
        } else {
            controller.avisarDocenteAusenciaPreenchimento();
        }
    }

    @FXML
    public void initialize() {
        col1Aluno.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Object[], String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<Object[], String> celula) {
                return new SimpleStringProperty((String) celula.getValue()[0]);
            }
        });
        col1Nota1.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Object[], Double>, ObservableValue<Double>>() {
            @Override
            public ObservableValue<Double> call(TableColumn.CellDataFeatures<Object[], Double> celula) {
                return new SimpleObjectProperty<Double>((Double) celula.getValue()[1]);
            }
        });
        col1Nota2.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Object[], Double>, ObservableValue<Double>>() {
            @Override
            public ObservableValue<Double> call(TableColumn.CellDataFeatures<Object[], Double> celula) {
                return new SimpleObjectProperty<Double>((Double) celula.getValue()[2]);
            }
        });
        col1Nota3.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Object[], Double>, ObservableValue<Double>>() {
            @Override
            public ObservableValue<Double> call(TableColumn.CellDataFeatures<Object[], Double> celula) {
                return new SimpleObjectProperty<Double>((Double) celula.getValue()[3]);
            }
        });

        tornarColunaEditavel(col1Aluno, 0, new DefaultStringConverter());
        tornarColunaEditavel(col1Nota1, 1, new DoubleStringConverter());
        tornarColunaEditavel(col1Nota2, 2, new DoubleStringConverter());
        tornarColunaEditavel(col1Nota3, 3, new DoubleStringConverter());

        ObservableList<Object[]> dadosObservados = FXCollections.observableArrayList(controller.getRelacaoNotas());
        tblNotas1.setItems(dadosObservados);
    }

    private boolean temAlteracao() {
        List<Object[]> atual = tblNotas1.getItems(), original = controller.getRelacaoNotas();

        if (atual.size() != original.size()) {
            return true;
        }

        for (int i = 0; i < atual.size(); i++) {
            if (!Arrays.deepEquals(atual.get(i), original.get(i))) {
                return true;
            }
        }

        return false;
    }

    private <T> void tornarColunaEditavel(TableColumn<Object[], T> coluna, int indice, StringConverter<T> conversor) {
        coluna.setCellFactory(TextFieldTableCell.forTableColumn(conversor));

        coluna.setOnEditCommit(new EventHandler<TableColumn.CellEditEvent<Object[], T>>() {
            @Override
            public void handle(TableColumn.CellEditEvent<Object[], T> evento) {
                Object[] linha = evento.getRowValue();
                linha[indice] = evento.getNewValue();
            }
        });
    }

    @Override
    public LancamentoNotasController controladorParametrizado() {
        return controller;
    }
}
