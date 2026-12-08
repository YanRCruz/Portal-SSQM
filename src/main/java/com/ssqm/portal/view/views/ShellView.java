package com.ssqm.portal.view.views;

import com.ssqm.portal.view.navigation.RegistradorBorderPaneSubTelas;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;

import java.util.List;

import org.kordamp.ikonli.javafx.FontIcon;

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

        String estiloBase = "-fx-background-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;";
        if (botoesMenu != null) {
            // Para desmarcar todos os botões da lista:
            for (Button btn : botoesMenu) {

                btn.setStyle(estiloBase + "-fx-text-fill: #f0f0eb;");

                if (btn.getParent() instanceof HBox hbox && hbox.getChildren().getFirst() instanceof FontIcon icone) {
                    icone.setIconColor(Color.web("#f0f0eb"));
                }
            }
        }

        // Para destacar o texto e o ícone do botão selecionado em azul:
        botaoClicado.setStyle(estiloBase + "-fx-text-fill: dodgerblue;");
        if (botaoClicado.getParent() instanceof HBox hbox && hbox.getChildren().getFirst() instanceof FontIcon icone) {
            icone.setIconColor(Color.DODGERBLUE);
        }

        this.botaoAtivo = botaoClicado;
        return true;
    }
}
