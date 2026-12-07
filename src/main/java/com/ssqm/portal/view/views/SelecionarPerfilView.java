package com.ssqm.portal.view.views;

import com.ssqm.portal.controller.controllers.SelecionarPerfilController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import org.kordamp.ikonli.javafx.FontIcon;

import java.util.List;

public class SelecionarPerfilView {

    public enum TipoPerfil {
        DISCENTE("Discente", "fas-user-graduate"),
        DOCENTE("Docente", "fas-chalkboard-teacher"),
        TAE("TAE", "far-address-card");

        private final String rotulo;
        private final String iconLiteral;

        TipoPerfil(String rotulo, String iconLiteral) {
            this.rotulo = rotulo;
            this.iconLiteral = iconLiteral;
        }

        public String getRotulo() {
            return rotulo;
        }

        public String getIconLiteral() {
            return iconLiteral;
        }
    }

    private final SelecionarPerfilController controller;

    private Button perfilClicado = null;
    private TipoPerfil tipoSelecionado = null;

    @FXML
    private HBox containerPerfis;

    public SelecionarPerfilView(SelecionarPerfilController controller) {
        this.controller = controller;
    }

    public void carregarPerfis(List<TipoPerfil> perfisDisponiveis) {
        containerPerfis.getChildren().clear();
        perfilClicado = null;
        tipoSelecionado = null;

        for (TipoPerfil tipo : perfisDisponiveis) {
            Button botao = criarBotaoPerfil(tipo);
            containerPerfis.getChildren().add(botao);
        }
    }

    private Button criarBotaoPerfil(TipoPerfil tipo) {
        Button btn = new Button(tipo.getRotulo());
        btn.setAlignment(Pos.BOTTOM_CENTER);
        btn.setContentDisplay(ContentDisplay.TOP);
        btn.setPrefSize(100.0, 92.0);
        btn.setMinSize(Button.USE_PREF_SIZE, Button.USE_PREF_SIZE);
        btn.setFont(Font.font("Yu Gothic UI Regular", 12.0));
        btn.setCursor(Cursor.HAND);
        HBox.setHgrow(btn, Priority.NEVER);

        FontIcon icon = new FontIcon(tipo.getIconLiteral());
        icon.setIconSize(45);
        btn.setGraphic(icon);

        DropShadow sombra = new DropShadow();
        sombra.setOffsetY(4.0);
        sombra.setColor(Color.color(0.725, 0.725, 0.725));
        btn.setEffect(sombra);

        // Aplica o estilo inicial desmarcado (#f0f0eb e #000000)
        aplicarEstilo(btn, false);

        btn.setOnAction(event -> selecionarPerfil(btn, tipo));
        return btn;
    }

    @FXML
    void onCancelarButtonClick(ActionEvent event) {
        controller.encerrar();
    }

    @FXML
    public void initialize() {
        carregarPerfis(controller.getPerfisDisponiveis());
    }

    @FXML
    void OnEntrarButtonClick(ActionEvent event) {
        if (tipoSelecionado == null) {
            controller.alertarAusenciaPreenchimento();
            return;
        }

        switch (tipoSelecionado) {
            case DISCENTE -> controller.entrarDiscente();
            case DOCENTE -> controller.entrarDocente();
            case TAE -> controller.informarIndisponibilidade();
        }
    }
    private void selecionarPerfil(Button botao, TipoPerfil tipo) {
        if (perfilClicado == botao) {
            aplicarEstilo(botao, false);
            perfilClicado = null;
            tipoSelecionado = null;
            return;
        }
        if (perfilClicado != null) {
            aplicarEstilo(perfilClicado, false);
        }

        aplicarEstilo(botao, true);
        perfilClicado = botao;
        tipoSelecionado = tipo;
    }

    private void aplicarEstilo(Button botao, boolean selecionado) {
        String corFundo = selecionado ? "#555555" : "#f0f0eb";
        String corTextoEIcone = selecionado ? "dodgerblue" : "#000000";

        botao.setStyle(String.format(
                "-fx-background-color: %s; -fx-text-fill: %s; -fx-background-radius: 8;",
                corFundo, corTextoEIcone));

        if (botao.getGraphic() instanceof FontIcon iconeGraphic) {
            iconeGraphic.setIconColor(Color.web(corTextoEIcone));
        }
    }
}