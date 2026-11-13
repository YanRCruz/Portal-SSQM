package com.ssqm.portal;

import com.ssqm.portal.util.GerenciadorAlerts;
import com.ssqm.portal.util.GerenciadorCenas;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

public class Main extends Application {
    boolean erroInicio = false;
    Exception mensagemErroInicio = null;
    static GerenciadorCenas gerenciadorCena = GerenciadorCenas.getGerenciadorUnico();

    @Override
    public void init(){
        try {
            // Inicialização dos leitores de dados do DAO
        } catch (Exception e) {
            // Como Alert não funciona aqui, avisa para start() não iniciar a aplicação.
            erroInicio = true;
            mensagemErroInicio = e;
        }
    }

    @Override
    public void start(Stage stage){
        if (erroInicio) {
            GerenciadorAlerts.mostrarAlertErro("Erro na inicializacao dos dados!",
                    "Não foi possivel carregar os dados, o programa sera encerrado.", mensagemErroInicio);
            Platform.exit();
            return;
        }

        if (!gerenciadorCena.configurarPrimaryStage(stage, 1024, 680, 850, 600)) {
            return;
        }

        Object controller = gerenciadorCena.irParaTela("login-view", "Portal SSQM - Login");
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
