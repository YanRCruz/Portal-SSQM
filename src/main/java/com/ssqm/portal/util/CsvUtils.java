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
                linha.append(DELIMITADOR_COLUNA);
            }

            String valor = (colunas[i] == null) ? "" : colunas[i];
            boolean precisaDeAspas = (colunas.length == 1 && valor.isEmpty()) || precisaDeAspas(valor);

            if (precisaDeAspas) {
                linha.append(ASPAS);
                for (int j = 0; j < valor.length(); j++) {
                    char caractere = valor.charAt(j);
                    if (caractere == ASPAS) {
                        linha.append(ASPAS).append(ASPAS);
                    } else {
                        linha.append(caractere);
                    }
                }
                linha.append(ASPAS);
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
        boolean dentroDeAspas = false, inicioDeCampo = true, aposFecharAspas = false;

        for (int i = 0; i < linha.length(); i++) {
            char caractere = linha.charAt(i);

            if (caractere == ASPAS) {
                if (dentroDeAspas) {
                    if (i + 1 < linha.length() && linha.charAt(i + 1) == ASPAS) {
                        campo.append(ASPAS);
                        i++;
                    } else {
                        dentroDeAspas = false;
                        inicioDeCampo = true;
                        aposFecharAspas = true;
                    }
                } else if (inicioDeCampo) {
                    dentroDeAspas = true;
                    aposFecharAspas = false;
                } else {
                    throw new IllegalArgumentException("Aspas inesperadas em meio de campo não delimitado por aspas.");
                }
            } else if (caractere == DELIMITADOR_COLUNA && !dentroDeAspas) {
                colunas.add(campo.toString());
                campo.setLength(0);
                inicioDeCampo = true;
                aposFecharAspas = false;
            } else {
                if (aposFecharAspas) {
                    throw new IllegalArgumentException("Caracteres inválidos após fechamento de aspas.");
                }
                campo.append(caractere);
                inicioDeCampo = false;
            }
        }

        if (dentroDeAspas) {
            throw new IllegalArgumentException("Linha CSV com campo entre aspas não finalizado.");
        }

        colunas.add(campo.toString());
        return colunas.toArray(new String[0]);
    }

    public static String juntarCamposInternos(String... campos) {
        if (campos == null || campos.length == 0) {
            return "";
        }

        StringBuilder resultado = new StringBuilder();

        for (int i = 0; i < campos.length; i++) {
            if (i > 0) {
                resultado.append(DELIMITADOR_INTERNO);
            }

            String valor = campos[i] == null ? "" : campos[i];
            for (int j = 0; j < valor.length(); j++) {
                char caractere = valor.charAt(j);
                if (caractere == ESCAPE_INTERNO || caractere == DELIMITADOR_INTERNO) {
                    resultado.append(ESCAPE_INTERNO);
                }
                resultado.append(caractere);
            }
        }

        return resultado.toString();
    }

    public static String[] separarCamposInternos(String texto) {
        if (texto == null || texto.isEmpty()) {
            return new String[0];
        }

        List<String> campos = new ArrayList<>();
        StringBuilder campo = new StringBuilder();
        boolean escape = false;

        for (int i = 0; i < texto.length(); i++) {
            char caractere = texto.charAt(i);

            if (escape) {
                campo.append(caractere);
                escape = false;
            } else if (caractere == ESCAPE_INTERNO) {
                escape = true;
            } else if (caractere == DELIMITADOR_INTERNO) {
                campos.add(campo.toString());
                campo.setLength(0);
            } else {
                campo.append(caractere);
            }
        }

        if (escape) {
            campo.append(ESCAPE_INTERNO);
        }
        campos.add(campo.toString());
        return campos.toArray(new String[0]);
    }

    private static boolean precisaDeAspas(String valor) {
        if (valor.isEmpty()) {
            return false;
        }

        if (Character.isWhitespace(valor.charAt(0)) || Character.isWhitespace(valor.charAt(valor.length()-1))) {
            return true;
        }

        return valor.indexOf(DELIMITADOR_COLUNA) >= 0 || valor.indexOf(ASPAS) >= 0 ||
                valor.indexOf('\n') >= 0 || valor.indexOf('\r') >= 0;
    }
}
