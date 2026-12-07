package com.ssqm.portal.view.navigation.loader;

import java.io.IOException;
import java.net.URL;

import com.ssqm.portal.controller.navigation.interfaces.IoInterface;
import com.ssqm.portal.controller.navigation.interfaces.ParametroNavegacao;
import com.ssqm.portal.controller.navigation.interfaces.ReceptorParametro;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.util.Callback;

public class InicializadorIo {
    private static final String CAMINHO_PASTA_FXMLS = "/com/ssqm/portal/fxmls/";
    private static final String formato = ".fxml";
    private final Roteador roteador;
    private Callback<Class<?>, Object> controllerInicializador;

    public InicializadorIo(Roteador roteador) {
        this.roteador = roteador;
    }

    public void setControllerInicializador(Callback<Class<?>, Object> controllerInicializador) {
        this.controllerInicializador = controllerInicializador;
    }

    public ConteudoIo gerarIointerface(IoInterface destino, ParametroNavegacao parametro)
            throws IOException, IllegalStateException {
        ConfiguracaoRotas config = roteador.getConfiguracaoTela(destino);
        String caminhoCompleto = CAMINHO_PASTA_FXMLS + config.caminhoPartindoDeFxmls() + formato;

        URL enderecoFXML = getClass().getResource(caminhoCompleto);
        if (enderecoFXML == null) {
            throw new IOException("Arquivo FXML não encontrado no endereço: " + caminhoCompleto);
        }

        FXMLLoader fxmlLoader = new FXMLLoader(enderecoFXML);
        if (controllerInicializador != null) {
            fxmlLoader.setControllerFactory(controllerInicializador);
        }

        Parent root = fxmlLoader.load();

        if (fxmlLoader.getController() == null) {
            System.err.println("\nAVISO: classe view (fxController) não encontrada no caminho: " + caminhoCompleto);
        }

        if (parametro != null) {
            if (fxmlLoader.getController() instanceof ReceptorParametro) {
                ReceptorParametro receptor = (ReceptorParametro) fxmlLoader.getController();
                receptor.receberParametro(parametro);
            } else {
                throw new IllegalArgumentException("A tela " + destino.name() + " não aceita parametros (não implementa ReceptorParametro).");
            }
        }

        return new ConteudoIo(config.titulo(), root);
    }
}
