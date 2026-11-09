package com.ssqm.portal.util;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;

public class GerenciadorTelas {
    private static final GerenciadorTelas gerenciadorUnico = new GerenciadorTelas();
    private final Deque<Cena> pilhaHistoricoTelas = new ArrayDeque<>();
    private static final String caminhoPastaViews = "/com/ssqm/portal/views/";
    private Stage stage;
    private int width, height;

    private GerenciadorTelas() {}

    public static GerenciadorTelas getGerenciadorUnico() {
        return gerenciadorUnico;
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public void setStageAndDimensions(Stage stage, int width, int height) {
        setStage(stage);
        try {
            if (width > 0 && height > 0) {
                this.width = width;
                this.height = height;
            } else {
                throw new IllegalArgumentException("Valor invalido de largura e/ou altura da janela.");
            }
        } catch (IllegalArgumentException e) {
            System.err.println("\nNao foi possivel criar a tela: " + e.getMessage());
            e.printStackTrace();
            Platform.exit();
        }
    }

    public <T> T irParaTela(String arquivoFXML, String nomeTela) {
        try {
            TransportadorCena<T> pacote = carregarCena(arquivoFXML, nomeTela);
            pilhaHistoricoTelas.push(new Cena(nomeTela, pacote.scene(), pacote.controller()));
            stage.show();

            return pacote.controller;

        } catch (IOException | IllegalStateException e) {
            GerenciadorAlerts.mostrarAlertErro("Nao foi possivel exibir a tela: " + nomeTela, "Contate o suporte para solucionar.", e);
            return null;
        }
    }

    public boolean temTelaAnterior() {
        return pilhaHistoricoTelas.size() > 1;
    }

    public <T> T voltarTelaAnterior() {
        if (temTelaAnterior()) {
            Cena cenaAtual = pilhaHistoricoTelas.pop(),  cenaAnterior = pilhaHistoricoTelas.peek();

            try {
                if (cenaAnterior == null) return null;

                stage.setTitle(cenaAnterior.nomeTela());
                stage.setScene(cenaAnterior.scene());

                //noinspection unchecked
                return (T) cenaAnterior.controller();

            } catch (IllegalStateException e) {
                pilhaHistoricoTelas.push(cenaAtual); // Se a operação deu errado, volte a tela que estava antes
                GerenciadorAlerts.mostrarAlertErro("Nao foi possivel voltar a tela: " + cenaAnterior.nomeTela(), "Contate o suporte para solucionar.", e);
            }
        }

        return null;
    }

    private <T> TransportadorCena<T> carregarCena(String arquivoFXML, String nomeTela) throws IOException, IllegalStateException {
        String caminhoTela = caminhoPastaViews + arquivoFXML + ".fxml";
        if (stage == null) throw new IllegalStateException("Stage nao incializado.");

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(caminhoTela));

        stage.setTitle(nomeTela);
        Parent root = fxmlLoader.load();
        Scene scene = (width < 1 || height < 1) ? new Scene(root) : new Scene(root, width, height);

        stage.setScene(scene);

        T controller = fxmlLoader.getController();
        if (controller == null) {
            System.err.println("\nAVISO: controlador não vinculado, aguarde.\n");
        }

        return new TransportadorCena<>(nomeTela, scene, controller);
    }

    public void reiniciarPilhaHistoricoTelas() {
        pilhaHistoricoTelas.clear();
        irParaTela("login-view", "Login");
    }

    private record TransportadorCena<T> (String nomeTela, Scene scene, T controller) {}
}