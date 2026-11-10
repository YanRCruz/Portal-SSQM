package com.ssqm.portal;

import com.ssqm.portal.util.GerenciadorAlerts;
import com.ssqm.portal.util.GerenciadorCenas;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

public class Main extends Application {
    boolean erroIncializacao = false;
    Exception mensagemErroIncializacao = null;
    static GerenciadorCenas gerenciadorTela = GerenciadorCenas.getGerenciadorUnico();

    @Override
    public void init(){
        try {
            // Inicialização dos leitores de dados do DAO
        } catch (Exception e) {
            // Como Alert não funciona aqui, avisa para start() não iniciar a aplicação.
            erroIncializacao = true;
            mensagemErroIncializacao = e;
        }
    }

    @Override
    public void start(Stage stage){
        if (erroIncializacao) {
            GerenciadorAlerts.mostrarAlertErro("Erro na inicializacao dos dados!",
                    "Não foi possivel carregar os dados, o programa sera encerrado.", mensagemErroIncializacao);
            Platform.exit();
            return;
        }

        gerenciadorTela.setStageAndDimensions(stage, 320, 240);
        Object controller = gerenciadorTela.irParaTela("login-view", "Login");
        if (controller == null) {
            Platform.exit();
        }

        stage.setOnCloseRequest(event -> {
            if (GerenciadorAlerts.mostrarAlertConfirmacao("Deseja mesmo sair?",
                    "Clique no botão ok para confirmar sua saida") == ButtonType.OK) {
                Platform.exit();
            } else {
                event.consume();
            }
        });
    }

    @Override
    public void stop() {
        // Se usado, deve possuir try para Exception e.
    }
}
