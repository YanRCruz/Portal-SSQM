package com.ssqm.portal.util;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.Deque;

public class GerenciadorCenas {
    private static final GerenciadorCenas gerenciadorUnico = new GerenciadorCenas();
    private static final String CAMINHO_PASTA_VIEWS = "/com/ssqm/portal/views/";

    private final Deque<Cena> pilhaHistoricoTelas = new ArrayDeque<>();
    private Stage primaryStage;
    private int inicialWidth, initalHeight;

    private GerenciadorCenas() {}

    public static GerenciadorCenas getGerenciadorUnico() {
        return gerenciadorUnico;
    }

    public Stage getPrimaryStage() {
        return primaryStage;
    }

    public boolean configurarPrimaryStage(Stage primaryStage, int width, int height, int minWidth, int minHeight) {
        try {
            if (primaryStage == null) {
                throw new IllegalArgumentException("O stage principal deve ser uma instância.");
            }
            if (!(width >= minWidth && height >= minHeight && minWidth > 0 && minHeight > 0)) {
                throw new IllegalArgumentException("Valor invalido de largura e/ou altura da janela.");
            }

            this.primaryStage = primaryStage;
            this.inicialWidth = width;
            this.initalHeight = height;
            primaryStage.setMinWidth(minWidth);
            primaryStage.setMinHeight(minHeight);
            return true;

        } catch (IllegalArgumentException e) {
            System.err.println("\nNao foi possivel criar a tela: " + e.getMessage());
            e.printStackTrace();
            Platform.exit();
            return false;
        }
    }

    public <T> T irParaTela(String caminhoFXML, String nomeTela) {
        String caminhoNormalizado = normalizarCaminhoFXML(caminhoFXML);
        if (!pilhaHistoricoTelas.isEmpty() && pilhaHistoricoTelas.peek().caminhoFXML().equals(caminhoNormalizado)) {
            //noinspection unchecked
            return (T) pilhaHistoricoTelas.peek().controller(); // Proteção contra duplo clique
        }

        try {
            TransportadorCena<T> pacote = carregarCena(caminhoNormalizado, nomeTela);
            pilhaHistoricoTelas.push(new Cena(caminhoNormalizado, nomeTela, pacote.scene(), pacote.controller()));
            aplicarCena(pacote.scene());
            primaryStage.setTitle(nomeTela);
            if (!primaryStage.isShowing()) {
                primaryStage.show();
                primaryStage.centerOnScreen();
            }

            return pacote.controller;

        } catch (IOException | IllegalStateException e) {
            GerenciadorAlerts.mostrarAlertErro("Nao foi possivel exibir a tela: " + nomeTela, "Contate o suporte para solucionar.", e);
            return null;
        }
    }

    public <T> T irParaTela(PastaView subpasta, String caminhoFXML, String nomeTela) {
        if (subpasta == null) {
            return irParaTela(caminhoFXML, nomeTela);
        }

        String caminhoComPasta = subpasta.getPasta() + "/" + normalizarCaminhoFXML(caminhoFXML);
        return irParaTela(caminhoComPasta, nomeTela);
    }

    public boolean temTelaAnterior() {
        return pilhaHistoricoTelas.size() > 1;
    }

    public <T> T voltarTelaAnterior() {
        if (!temTelaAnterior()) {
            return null;
        }

        Cena cenaAtual = pilhaHistoricoTelas.pop(), cenaAnterior = pilhaHistoricoTelas.peek();

        try {
            aplicarCena(cenaAnterior.scene());
            primaryStage.setTitle(cenaAnterior.nomeTela());

            //noinspection unchecked
            return (T) cenaAnterior.controller();

        } catch (IllegalStateException e) {
            pilhaHistoricoTelas.push(cenaAtual); // Se a operação deu errado, volte a tela que estava antes
            GerenciadorAlerts.mostrarAlertErro("Nao foi possivel voltar a tela: " + cenaAnterior.nomeTela(), "Contate o suporte para solucionar.", e);
        }

        return null;
    }

    public void reiniciarHistoricoTelas() {
        pilhaHistoricoTelas.clear();
        irParaTela("login-view", "Portal SSQM - Login");
    }

    private <T> TransportadorCena<T> carregarCena(String caminhoNormalizado, String nomeTela) throws IOException, IllegalStateException {
        if (primaryStage == null) {
            throw new IllegalStateException("Stage nao atribuido.");
        }

        String caminhoTela = CAMINHO_PASTA_VIEWS + caminhoNormalizado;
        URL enderecoFXML = getClass().getResource(caminhoTela);

        if (enderecoFXML == null) {
            throw new IOException("Arquivo FXML não encontrado no endereço: " + caminhoTela);
        }

        FXMLLoader fxmlLoader = new FXMLLoader(enderecoFXML);

        Parent root = fxmlLoader.load();
        Scene scene, cenaExibindo = getPrimaryStage().getScene();
        scene = cenaExibindo == null ? new Scene(root, inicialWidth, initalHeight) : new Scene(root, cenaExibindo.getWidth(), cenaExibindo.getHeight());

        T controller = fxmlLoader.getController();
        if (controller == null) {
            System.err.println("\nAVISO: controlador não vinculado no caminho: " + caminhoTela);
        }

        return new TransportadorCena<>(caminhoNormalizado, nomeTela, scene, controller);
    }

    private String normalizarCaminhoFXML(String caminhoFXML) {
        if (caminhoFXML == null || caminhoFXML.isBlank()) {
            return "";
        }

        String nomeArquivo = caminhoFXML.trim();
        if (nomeArquivo.startsWith("/")) {
            nomeArquivo = nomeArquivo.substring(1);
        }
        if (!nomeArquivo.endsWith(".fxml")) {
            nomeArquivo += ".fxml";
        }

        return nomeArquivo;
    }

    private void aplicarCena(Scene scene) {
        if (!primaryStage.isShowing()) {
            primaryStage.setScene(scene);
            return;
        }

        double width = primaryStage.getWidth(), height = primaryStage.getHeight();
        boolean maximizada = primaryStage.isMaximized();

        primaryStage.setScene(scene);

        if (maximizada) {
            primaryStage.setMaximized(true);
        } else {
            primaryStage.setWidth(width);
            primaryStage.setHeight(height);

        }
    }

    private record TransportadorCena<T> (String caminhoFXML, String nomeTela, Scene scene, T controller) {}
}