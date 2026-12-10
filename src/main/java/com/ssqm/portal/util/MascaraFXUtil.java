package com.ssqm.portal.util;

import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.util.converter.DoubleStringConverter;

import java.util.function.UnaryOperator;

public final class MascaraFXUtil {

    private MascaraFXUtil() {}

    public static void aplicarCpf(TextField campo) {
        aplicarMascaraFixa(campo, "###.###.###-##", 11);
    }

    public static void aplicarTelefone(TextField campo) {
        aplicarMascaraFixa(campo, "(##) #####-####", 11);
    }

    public static void aplicarData(TextField campo) {
        aplicarMascaraFixa(campo, "##/##/####", 8);
    }

    public static void aplicarNotaDecimal(TextField campo) {
        UnaryOperator<TextFormatter.Change> filtro = change -> {
            String novoTexto = change.getControlNewText();
            if (novoTexto.isEmpty()) {
                return change;
            }
            if (!novoTexto.matches("\\d{1,2}(\\.\\d{0,2})?")) {
                return null;
            }
            try {
                double valor = Double.parseDouble(novoTexto);
                return (valor >= 0.0 && valor <= 10.0) ? change : null;
            } catch (NumberFormatException e) {
                return null;
            }
        };
        campo.setTextFormatter(new TextFormatter<>(new DoubleStringConverter(), null, filtro));
    }

    
    public static String extrairSomenteDigitos(String textoMascarado) {
        return textoMascarado == null ? "" : textoMascarado.replaceAll("\\D", "");
    }

    private static void aplicarMascaraFixa(TextField campo, String padrao, int maxDigitos) {
        UnaryOperator<TextFormatter.Change> filtro = change -> {
            String apenasDigitos = change.getControlNewText().replaceAll("\\D", "");
            if (apenasDigitos.length() > maxDigitos) {
                apenasDigitos = apenasDigitos.substring(0, maxDigitos);
            }

            StringBuilder formatado = new StringBuilder();
            int indiceDigito = 0;

            for (int i = 0; i < padrao.length() && indiceDigito < apenasDigitos.length(); i++) {
                char c = padrao.charAt(i);
                if (c == '#') {
                    formatado.append(apenasDigitos.charAt(indiceDigito++));
                } else {
                    formatado.append(c);
                }
            }

            String resultado = formatado.toString();
            change.setText(resultado);
            change.setRange(0, change.getControlText().length());
            change.setCaretPosition(resultado.length());
            change.setAnchor(resultado.length());
            return change;
        };

        campo.setTextFormatter(new TextFormatter<>(filtro));
    }
}