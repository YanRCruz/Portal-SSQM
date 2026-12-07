package com.ssqm.portal.view.navigation.managers;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;
import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;
import com.ssqm.portal.controller.navigation.iointerfaces.SubTela;
import com.ssqm.portal.view.navigation.RegistradorBorderPaneSubTelas;
import com.ssqm.portal.view.navigation.loaders.ConteudoIo;
import com.ssqm.portal.view.navigation.loaders.InicializadorIo;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class GerenciadorSubBorderPane implements NavegadorSubTelas, RegistradorBorderPaneSubTelas {
    private final InicializadorIo inicializador;
    private final ExibidorMensagem exibidor;
    private BorderPane borderPane;

    public GerenciadorSubBorderPane(InicializadorIo inicializador, ExibidorMensagem exibidor) {
        this.inicializador = inicializador;
        this.exibidor = exibidor;
    }

    @Override
    public void registrarBorderPane(BorderPane borderPane) {
        this.borderPane = borderPane;
    }

    @Override
    public void limparBorderPane() {
        this.borderPane = null;
    }

    @Override
    public boolean mudarSubTelaCentral(SubTela destino) {
        return configurarSubTelaIO(destino, null);
    }

    @Override
    public boolean mudarSubTelaCentral(SubTela destino, ParametroNavegacao parametro) {
        return configurarSubTelaIO(destino, parametro);
    }

    private boolean configurarSubTelaIO(SubTela destino, ParametroNavegacao parametro) {
        if (borderPane == null) {
            exibidor.exibirErro("Erro ao tentar mudar a tela", "Sem conteiner definido, contate o suporte.");
            return false;
        }

        try {
            ConteudoIo conteudo = inicializador.gerarIointerface(destino, parametro);
            borderPane.setCenter(conteudo.root());
            return true;

        } catch (IOException | IllegalArgumentException | IllegalStateException e) {
            exibidor.exibirErro("Erro ao tentar trocar a tela.", "contate o suporte.", e);
        }

        return false;
    }
}
