package com.ssqm.portal.view.views;

import com.ssqm.portal.view.navigation.RegistradorBorderPaneSubTelas;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;

import java.util.List;

public abstract class ShellView {
    private final RegistradorBorderPaneSubTelas registrador; 
    private List <Button> botoesMenu;

    private Button botaoAtivo;

    protected ShellView(RegistradorBorderPaneSubTelas registrador){
        this.registrador = registrador;
    }

    protected void configurarShell(BorderPane borderPaneCentral, List<Button> botoesMenu) {
        registrador.registrarBorderPane(borderPaneCentral);
        this.botoesMenu = botoesMenu;
    }
    protected boolean selecionarBotaoMenu(Button botaoClicado) {
        if (botaoClicado == null || botaoClicado == botaoAtivo) {
            return false;
        }
        if (botoesMenu != null) {
            for (Button b : botoesMenu) {
                if (b != null) {
                    b.getStyleClass().remove("menu-ativo");
                    b.setStyle("-fx-background-color: black;"); // Apaga o azul do anterior
                }
            }
        }
        botaoClicado.getStyleClass().add("menu-ativo");
        botaoClicado.setStyle("-fx-background-color: dodgerblue;"); // Pinta o atual de azul
        botaoAtivo = botaoClicado;
        return true;
    }
}
