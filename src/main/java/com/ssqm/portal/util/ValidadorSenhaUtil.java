package com.ssqm.portal.util;

public class ValidadorSenhaUtil {
    private static final int TAMANHO_MINIMO = 8;
    private static final int TAMANHO_MAXIMO = 160;

    private ValidadorSenhaUtil() {}

    public static void validar(char[] senha) {
        if (senha == null) {
            throw new IllegalArgumentException("A senha não pode ser null.");
        }

        if (senha.length < TAMANHO_MINIMO || senha.length > TAMANHO_MAXIMO) {
            throw new IllegalArgumentException("A senha deve conter entre " + TAMANHO_MINIMO + " e " + TAMANHO_MAXIMO + " caracteres.");
        }

        boolean possuiLetra = false;
        boolean possuiDigito = false;

        for (char c: senha) {
            if (Character.isWhitespace(c) || Character.isISOControl(c)) {
                throw new IllegalArgumentException("A senha não pode conter espaços ou caracteres de controle.");
            }

            if (Character.isLetter(c)) {
                possuiLetra = true;
            }

            if (Character.isDigit(c)) {
                possuiDigito = true;
            }
        }

        if (!possuiLetra || !possuiDigito) {
            throw new IllegalArgumentException("A senha deve conter ao menos uma letra e um número.");
        }
    }
}
