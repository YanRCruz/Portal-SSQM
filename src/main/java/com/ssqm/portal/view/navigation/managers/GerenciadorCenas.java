package com.ssqm.portal.view.navigation.managers;

import com.ssqm.portal.controller.navigation.iointerfaces.TelaDestino;
import com.ssqm.portal.controller.navigation.navigators.*;
import com.ssqm.portal.view.navigation.RegistradorBorderPaneSubTelas;
import com.ssqm.portal.view.navigation.loaders.ConteudoIo;
import com.ssqm.portal.view.navigation.loaders.InicializadorIo;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;

public class GerenciadorCenas implements NavegadorTelas {
    private final InicializadorIo inicializador;
    private final ExibidorMensagem exibidor;
    private final RegistradorBorderPaneSubTelas registrador;
    private final NavegadorJanelas navegadorJanelas;

    private Deque<Cena> pilhaCenas = new ArrayDeque<>();
    private Stage primaryStage;
    private int inicialWidth, inicialHeight;

    public GerenciadorCenas(ExibidorMensagem exibidor, InicializadorIo inicializador, RegistradorBorderPaneSubTelas registrador,
                            NavegadorJanelas navegadorJanelas, Stage primaryStage, int width, int height, int minWidth, int minHeight) {
        this.inicializador = inicializador;
        this.exibidor = exibidor;
        this.registrador = registrador;
        this.navegadorJanelas = navegadorJanelas;
        configurarPrimaryStage(primaryStage, width, height, minWidth, minHeight);
    }

    private void configurarPrimaryStage(Stage primaryStage, int width, int height, int minWidth, int minHeight) throws IllegalArgumentException {
        if (primaryStage == null) {
            throw new IllegalArgumentException("O stage principal deve ser uma instância.");
        }
        if (!(width >= minWidth && height >= minHeight && minWidth > 0 && minHeight > 0)) {
            throw new IllegalArgumentException("Valor invalido de largura e/ou altura da janela.");
        }

        this.primaryStage = primaryStage;
        this.inicialWidth = width;
        this.inicialHeight = height;
        this.primaryStage.setMinWidth(minWidth);
        this.primaryStage.setMinHeight(minHeight);
    }

    @Override
    public boolean irParaTela(TelaDestino destino) {
        return configurarTelaIO(destino, null);
    }

    @Override
    public boolean irParaTela(TelaDestino destino, ParametroNavegacao parametro) {
        return configurarTelaIO(destino, parametro);
    }

    @Override
    public boolean temTelaAnterior() {
        return pilhaCenas.size() > 1;
    }

    @Override
    public boolean voltarTelaAnterior() {
        if (!temTelaAnterior()) {
            return false;
        }

        Cena cenaAtual = pilhaCenas.pop(), cenaAnterior = pilhaCenas.peek();

        try {
            if (cenaAnterior == null) {
                throw new IllegalStateException("Cena anterior não válida.");
            }

            aplicarCena(cenaAnterior.scene(), cenaAnterior.titulo());
            return true;

        } catch (IllegalStateException e) {
            pilhaCenas.push(cenaAtual); // Se a operação deu errado, volte a tela que estava antes
            String preenchimento = (cenaAnterior == null) ? " " : ": " + cenaAnterior.titulo();
            exibidor.exibirErro("Nao foi possivel voltar a tela" + preenchimento, "Contate o suporte para solucionar.", e);
        }

        return false;
    }

    @Override
    public void reiniciarHistoricoTelas(TelaDestino destino) {
        reiniciarHistoricoTelas(destino, null);
    }

    @Override
    public void reiniciarHistoricoTelas(TelaDestino destino, ParametroNavegacao parametro) {
        navegadorJanelas.reiniciarHistoricoJanelas();
        registrador.limparBorderPane();

        Deque<Cena> pilhaReserva = new ArrayDeque<>(pilhaCenas);
        pilhaCenas.clear();
        if (irParaTela(destino, parametro)) {
            pilhaReserva.clear();
        } else {
            pilhaCenas = new ArrayDeque<>(pilhaReserva);
        }
    }

    private void aplicarCena(Scene scene, String titulo) {
        if (!primaryStage.isShowing()) {
            primaryStage.setScene(scene);
            primaryStage.setTitle(titulo);

            primaryStage.setWidth(inicialWidth);
            primaryStage.setHeight(inicialHeight);

            primaryStage.show();
            primaryStage.centerOnScreen();
            return;
        }

        double width = primaryStage.getWidth(), height = primaryStage.getHeight();
        boolean maximizada = primaryStage.isMaximized();

        primaryStage.setScene(scene);
        primaryStage.setTitle(titulo);

        if (maximizada) {
            primaryStage.setMaximized(true);
        } else {
            primaryStage.setWidth(width);
            primaryStage.setHeight(height);

        }
    }

    private boolean configurarTelaIO(TelaDestino destino, ParametroNavegacao parametro) {
        if (!pilhaCenas.isEmpty() && pilhaCenas.peek().tela().equals(destino) && parametro == null) {
            return true; // Proteção contra duplo clique
        }

        ConteudoIo conteudoIO = null;
        try {
            conteudoIO = inicializador.gerarIointerface(destino, parametro);
            Scene novaScene = new Scene(conteudoIO.root());

            aplicarCena(novaScene, conteudoIO.titulo());
            pilhaCenas.push(new Cena(destino, novaScene, conteudoIO.titulo()));

            return true;

        } catch (IOException | IllegalStateException | IllegalArgumentException e) {
            String titulo = (conteudoIO != null && conteudoIO.titulo() != null) ? conteudoIO.titulo() : destino.name();
            exibidor.exibirErro("Nao foi possivel exibir a tela: " + titulo, "Contate o suporte para solucionar.", e);
            return false;
        }
    }
}