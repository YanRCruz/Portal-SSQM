package com.ssqm.portal.view.navigation.managers;

import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;
import com.ssqm.portal.view.navigation.loaders.ConteudoIo;
import com.ssqm.portal.view.navigation.loaders.InicializadorIo;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import javafx.event.EventHandler;

import java.io.IOException;
import java.util.*;

public class GerenciadorPalcos implements NavegadorJanelas {
    private final InicializadorIo inicializador;
    private final ExibidorMensagem exibidor;
    private final Stage stage;
    private final Map<JanelaDestino, Stage> palcosPorJanela = new LinkedHashMap<>();

    public GerenciadorPalcos(InicializadorIo inicializador, ExibidorMensagem exibidor, Stage stage) {
        this.inicializador = inicializador;
        this.exibidor = exibidor;
        this.stage = stage;
    }

    @Override
    public boolean abrirJanela(JanelaDestino destino, boolean bloquearJanelaPai) {
        return configurarJanelaIO(destino, bloquearJanelaPai, null);
    }

    @Override
    public boolean abrirJanela(JanelaDestino destino, boolean bloquearJanelaPai, ParametroNavegacao parametro) {
        return configurarJanelaIO(destino, bloquearJanelaPai, parametro);
    }

    @Override
    public void fecharJanela(JanelaDestino janela) {
        Stage palco = palcosPorJanela.remove(janela);
        if (palco != null && palco.isShowing()) {
            palco.close();
        }
    }

    @Override
    public void reiniciarHistoricoJanelas() {
        for (Stage palco: List.copyOf(palcosPorJanela.values())) {
            palco.close();
        }

        palcosPorJanela.clear();
    }

    private DimensaoModal tradutorModal(JanelaDestino destino) {
        switch (destino.getComplexidade()) {
            case SIMPLES:
                return DimensaoModal.SIMPLES;
            case INTERMEDIARIO:
                return DimensaoModal.INTERMEDIARIO;
            case COMPLEXO:
                return DimensaoModal.COMPLEXO;
            default:
                throw new IllegalArgumentException("Complexidade de janela inválida.");
        }
    }

    private boolean configurarJanelaIO(JanelaDestino destino, boolean bloquearJanelaPai, ParametroNavegacao parametro) {
        Stage palcoExistente = palcosPorJanela.get(destino);
        if (palcoExistente != null) {
            if (parametro != null) {
                exibidor.exibirAviso("Janela já aberta", "Feche a janela para abrir com outros dados.");
                return false;
            }

            palcoExistente.toFront();
            return true;
        }

        try {
            DimensaoModal dimensao = tradutorModal(destino);
            ConteudoIo conteudo = inicializador.gerarIointerface(destino, parametro);

            Stage novoStage = new Stage();
            novoStage.setMinWidth(dimensao.getWidth());
            novoStage.setWidth(dimensao.getWidth());
            novoStage.setMinHeight(dimensao.getHeight() + 32);
            novoStage.setHeight(dimensao.getHeight() + 32);

            novoStage.setTitle(conteudo.titulo());
            novoStage.setScene(new Scene(conteudo.root()));

            if (bloquearJanelaPai) {
                novoStage.initModality(Modality.WINDOW_MODAL);
                novoStage.initOwner(JanelaEmUso.getJanelaEmUso(stage));
            }

            novoStage.setOnHidden(new EventHandler<WindowEvent>() {
                @Override
                public void handle(WindowEvent event) {
                    palcosPorJanela.remove(destino);
                }
            });
            novoStage.show();

            palcosPorJanela.put(destino, novoStage);
            return true;

        } catch (IOException e) {
            exibidor.exibirErro("Não foi possível abrir a janela: " + destino.name(), "Contate o suporte.", e);
        } catch (Exception e) {
            exibidor.exibirErro("Erro ao tentar criar a janela: " + destino.name(), "Contate o suporte.", e);
        }

        return false;
    }
}
