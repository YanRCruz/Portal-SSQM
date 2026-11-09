package com.ssqm.portal.util;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextArea;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;

import java.io.PrintWriter;
import java.io.StringWriter;

public class GerenciadorAlerts {
    public static void mostrarAlertErro(String cabecalho, String conteudo) {
        gerarAlert(Alert.AlertType.ERROR, "ERRO", cabecalho, conteudo).showAndWait();
    }

    public static void mostrarAlertErro(String cabecalho, String conteudo, Exception excecaoDisparada) {
        Alert alert = gerarAlert(Alert.AlertType.ERROR, "ERRO NO SISTEMA", cabecalho, conteudo);

        criarMostrarDetalhesAlert(alert, excecaoDisparada);
        alert.showAndWait();

        System.err.println("\n===========================\nERRO: " + cabecalho + " - " + excecaoDisparada.getMessage());
        excecaoDisparada.printStackTrace();
        System.err.println("===========================\n");
    }

    public static ButtonType mostrarAlertConfirmacao(String cabecalho, String conteudo) {
        return gerarAlert(Alert.AlertType.CONFIRMATION, "CONFIRMAÇÃO", cabecalho, conteudo).showAndWait().orElse(ButtonType.CANCEL);
    }

    private static Alert gerarAlert(Alert.AlertType type, String titulo, String cabecalho, String conteudo) {
        Alert alert = new Alert(type);
        alert.setTitle(titulo);
        alert.setHeaderText(cabecalho);
        alert.setContentText(conteudo);

        return alert;
    }

    private static void criarMostrarDetalhesAlert(Alert alert, Exception excecao) {
        StringWriter sw = new StringWriter(); // Para capturar o texto da exceção em vez de dispará-la no terminal.
        PrintWriter writer = new PrintWriter(sw);
        excecao.printStackTrace(writer);
        String textoTrajetoErro = sw.toString();

        TextArea txaErro = new TextArea(textoTrajetoErro);
        txaErro.setEditable(false);
        txaErro.setPrefRowCount(12);

        // As linhas abaixo são para que o erro ocupe o espaço disponível.
        txaErro.setMaxHeight(Double.MAX_VALUE);
        txaErro.setMaxWidth(Double.MAX_VALUE);
        GridPane.setVgrow(txaErro, Priority.ALWAYS);
        GridPane.setHgrow(txaErro, Priority.ALWAYS);

        GridPane gdExpansivel = new GridPane();
        gdExpansivel.setMaxWidth(Double.MAX_VALUE);
        gdExpansivel.setMaxHeight(Double.MAX_VALUE);
        gdExpansivel.add(txaErro, 0, 0);

        alert.getDialogPane().setExpandableContent(gdExpansivel);
    }
}
