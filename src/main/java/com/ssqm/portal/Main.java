package com.ssqm.portal;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

import java.io.IOException;

public class Main extends Application {
    boolean erroIncializacao = false;
    String mensagemErroIncializacao = "";

    @Override
    public void init(){
        try {
            // Inicialização dos leitores de dados
        } catch (Exception e) {
            // Como Alert não funciona aqui, avisa para start() não iniciar a aplicação.
            erroIncializacao = true;
            mensagemErroIncializacao = e.getMessage();
        }
    }

    @Override
    public void start(Stage stage) throws IOException {
        if (erroIncializacao) {
            mostrarAlertErro("Erro na inicializacao dos dados!", mensagemErroIncializacao);
            Platform.exit();
        }

        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("views/hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();

        stage.setOnCloseRequest(Main::salvarDadosFechamento);
    }

    @Override
    public void stop() {
        try {
            // Encerramentos adicionais
        } catch (Exception e) {
            // Se algo der errado aqui, avise via System.err.println()
        }
    }

    private static void salvarDadosFechamento(WindowEvent event) {
        //Com o Alert de confirmação, talvez não seja necessário esse try abaixo.
        try {
            // Verifique se o usuário deseja sair mesmo.
        } catch (Exception e) {
            // Trate caso o usuário nn digite algo correto
        }

        try {
            // Salvamento de dados do DAO (deve ser invocado um método da classe dele de salvamento)
            // Se tudo der certo, Plataform.exit() manda direto para a função exit()
        } catch (Exception e) {
            // Tentativa de criar um arquivo de log para nn perder os dados, caso esse dê errado, avise que nn foi possível salvar os dados modificados ao usuário.
            mostrarAlertErro("Não foi possivel salvar os arquivos.", e.getMessage());
        }
    }

    private static void mostrarAlertErro(String cabecalho, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erro");
        alert.setHeaderText(cabecalho);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
