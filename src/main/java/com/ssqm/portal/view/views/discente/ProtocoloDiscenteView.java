package com.ssqm.portal.view.views.discente;

import com.ssqm.portal.controller.controllers.discente.ProtocoloDiscenteController;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;

public class ProtocoloDiscenteView {
    private final ProtocoloDiscenteController controller;

    public ProtocoloDiscenteView(ProtocoloDiscenteController controller) {
        this.controller = controller;
    }

    @FXML
    private final ComboBox<String> cbTipoRequerimento = new ComboBox<>();

    @FXML 
    public void initialize() {
        ObservableList<String> opcoes = FXCollections.observableArrayList(
            "Trancamento de Disciplina",
            "Revisão de Nota / Prova",
            "Segunda Chamada de Avaliação",
            "Declaração de Vínculo",
            "Histórico Escolar Atualizado",
            "Aproveitamento de Estudos / Equivalência",
            "Isenção de Disciplina",
            "Revisão de Faltas",
            "Outros Assuntos / Requerimento Geral"
        );

        cbTipoRequerimento.setItems(opcoes);
    }

    @FXML
    public void OnNovoProtocoloButtonClick() {
        controller.criarNovoProtocolo();
    }
}
