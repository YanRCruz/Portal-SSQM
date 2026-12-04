package com.ssqm.portal.view.views;

import com.ssqm.portal.controller.controllers.SelecionarPerfilController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import org.kordamp.ikonli.javafx.FontIcon;

import java.util.HashSet;
import java.util.Set;

public class SelecionarPerfilView {

    private final SelecionarPerfilController controller;
    private final Set<Button> botoesSelecionados = new HashSet<>();

    public SelecionarPerfilView(SelecionarPerfilController controller) {
        this.controller = controller;
    }

    @FXML
    void onCancelarButtonClick(ActionEvent event) {
        controller.encerrar();
    }

    @FXML
    void OnEntrarButtonClick(ActionEvent event) {
        controller.entrarDiscente();
    }

    @FXML
    public void initialize() {
    }

    @FXML
    private void onPerfilButtonClick(ActionEvent event) {
        Button botaoClicado = (Button) event.getSource();

        if (botoesSelecionados.contains(botaoClicado)) {
            aplicarEstilo(botaoClicado, false);
            botoesSelecionados.remove(botaoClicado);
        } else {
            aplicarEstilo(botaoClicado, true);
            botoesSelecionados.add(botaoClicado);
        }
    }

    private void aplicarEstilo(Button botao, boolean selecionado) {
        String corFundo = selecionado ? "#555555" : "#f0f0eb";
        String corTextoEIcone = selecionado ? "dodgerblue" : "#000000";

        // 1. Pinta apenas o fundo e a letra do botão clicado
        botao.setStyle(String.format(
            "-fx-background-color: %s; -fx-text-fill: %s; -fx-background-radius: 8;",
            corFundo, corTextoEIcone
        ));

        // 2. Se o FontIcon estiver dentro da propriedade graphic do Button
        if (botao.getGraphic() instanceof FontIcon iconeGraphic) {
            iconeGraphic.setIconColor(Color.web(corTextoEIcone));
        }
    }
}