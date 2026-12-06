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

    private Button perfilClicado = null;

    @FXML
    private Button btnDiscente;
    @FXML
    private Button btnDocente;
    @FXML
    private Button btnTAE;

    public SelecionarPerfilView(SelecionarPerfilController controller) {
        this.controller = controller;
    } 

    @FXML
    void onDiscenteButtonClick(ActionEvent event) {
        selecionarPerfil(btnDiscente);
    }

    @FXML
    void onDocenteButtonClick(ActionEvent event) {
        selecionarPerfil(btnDocente);
    }

    @FXML
    void onTAEButtonClick(ActionEvent event) {
        selecionarPerfil(btnTAE);
   }

    @FXML
    void onCancelarButtonClick(ActionEvent event) {
        controller.encerrar();
    }

    @FXML
    void OnEntrarButtonClick(ActionEvent event) {
        if(perfilClicado == null){
            return;
        }

        if(perfilClicado == btnDiscente){ 
            controller.entrarDiscente();
        }
        else if (perfilClicado == btnDocente){
            controller.entrarDocente();
        }
        else if (perfilClicado == btnTAE){
            controller.entrarDocente();
        }
    }

    @FXML
    public void initialize() {
    }

    @FXML
    private void selecionarPerfil(Button botao) {
        if (perfilClicado == botao) {
            aplicarEstilo(botao, false);
            perfilClicado = null;
            return;
        }
        if (perfilClicado != null) {
            aplicarEstilo(perfilClicado, false);
        }

        aplicarEstilo(botao, true);
        perfilClicado = botao;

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