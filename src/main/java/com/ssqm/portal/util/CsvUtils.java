package com.ssqm.portal.util;

import java.util.ArrayList;
import java.util.List;

public final class CsvUtils {
    private static final char DELIMITADOR_COLUNA = ';';
    private static final char DELIMITADOR_INTERNO = '|';
    private static final char ASPAS = '"';
    private static final char ESCAPE_INTERNO = '\\';

    private CsvUtils() {
    }

    public static String montarLinha(String... colunas) {
        if (colunas == null || colunas.length == 0) {
            return "";
        }

        StringBuilder linha = new StringBuilder();

        for (int i = 0; i < colunas.length; i++) {
            if (i > 0) {
                linha.append(';');
            }

            String valor = colunas[i] == null ? "" : colunas[i];
            boolean precisaDeAspas = valor.contains(";") || valor.contains("\"") || valor.contains("\n") || valor.contains("\r");

            if (precisaDeAspas) {
                linha.append('"');
                for (int j = 0; j < valor.length(); j++) {
                    char caractere = valor.charAt(j);
                    if (caractere == '"') {
                        linha.append("\"\"");
                    } else {
                        linha.append(caractere);
                    }
                }
                linha.append('"');
            } else {
                linha.append(valor);
            }
        }

        return linha.toString();
    }

    public static String[] separarLinha(String linha) {
        if (linha == null || linha.isEmpty()) {
            return new String[0];
        }

        if (linha.charAt(0) == '\uFEFF') {
            linha = linha.substring(1);
            if (linha.isEmpty()) {
                return new String[0];
            }
        }

        List<String> colunas = new ArrayList<>();
        StringBuilder campo = new StringBuilder();
        boolean dentroDeAspas = false;

        for (int i = 0; i < linha.length(); i++) {
            char caractere = linha.charAt(i);

            if (caractere == '"') {
                if (dentroDeAspas && i + 1 < linha.length() && linha.charAt(i + 1) == '"') {
                    campo.append('"');
                    i++;
                } else {
                    dentroDeAspas = !dentroDeAspas;
                }
            } else if (caractere == ';' && !dentroDeAspas) {
                colunas.add(campo.toString());
                campo.setLength(0);
            } else {
                campo.append(caractere);
            }
        }

        colunas.add(campo.toString());
        return colunas.toArray(new String[0]);
    }

    public static String juntarCamposInternos(String... campos) {
        StringBuilder resultado = new StringBuilder();

        for (int i = 0; i < campos.length; i++) {
            if (i > 0) {
                resultado.append('|');
            }

            String valor = campos[i] == null ? "" : campos[i];
            for (int j = 0; j < valor.length(); j++) {
                char caractere = valor.charAt(j);
                if (caractere == '\\' || caractere == '|') {
                    resultado.append('\\');
                }
                resultado.append(caractere);
            }
        }

        return resultado.toString();
    }

    public static String[] separarCamposInternos(String texto) {
        List<String> campos = new ArrayList<>();
        StringBuilder campo = new StringBuilder();
        boolean escape = false;

        if (texto == null || texto.isEmpty()) {
            return new String[0];
        }

        for (int i = 0; i < texto.length(); i++) {
            char caractere = texto.charAt(i);

            if (escape) {
                campo.append(caractere);
                escape = false;
            } else if (caractere == '\\') {
                escape = true;
            } else if (caractere == '|') {
                campos.add(campo.toString());
                campo.setLength(0);
            } else {
                campo.append(caractere);
            }
        }

        if (escape) {
            campo.append('\\');
        }
        campos.add(campo.toString());
        return campos.toArray(new String[0]);
    }
}
