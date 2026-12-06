package com.ssqm.portal.model.valueobjects;

public record CPF(String numero) {
    public CPF {
        if (numero == null) {
            throw new IllegalArgumentException("O CPF deve ser informado.");
        }
        numero = somenteDigitos(numero);
        if (numero.length() != 11 || !cpfValido(numero)) {
            throw new IllegalArgumentException("CPF inválido.");
        }
    }

    public String formatado() {
        return numero.substring(0, 3) + "."
                + numero.substring(3, 6) + "."
                + numero.substring(6, 9) + "-"
                + numero.substring(9, 11);
    }

    public String mascarado() {
        return "***." +  numero.substring(3, 6) + "." + numero.substring(6, 9) + "-**";
    }

    static String somenteDigitos(String texto) {
        String resultado = "";
        for (int i = 0; i < texto.length(); i++) {
            char caractere = texto.charAt(i);
            if (caractere >= '0' && caractere <= '9') {
                resultado = resultado + caractere;
            }
        }
        return resultado;
    }

    private static boolean cpfValido(String cpf) {
        boolean todosIguais = true;
        for (int i = 1; i < cpf.length(); i++) {
            if (cpf.charAt(i) != cpf.charAt(0)) {
                todosIguais = false;
            }
        }
        if (todosIguais) {
            return false;
        }

        int soma = 0;
        for (int i = 0; i < 9; i++) {
            soma = soma + (cpf.charAt(i) - '0') * (10 - i);
        }
        int primeiro = (soma * 10) % 11;
        if (primeiro == 10) {
            primeiro = 0;
        }
        if (primeiro != cpf.charAt(9) - '0') {
            return false;
        }

        soma = 0;
        for (int i = 0; i < 10; i++) {
            soma = soma + (cpf.charAt(i) - '0') * (11 - i);
        }
        int segundo = (soma * 10) % 11;
        if (segundo == 10) {
            segundo = 0;
        }
        return segundo == cpf.charAt(10) - '0';
    }

    @Override
    public String toString() {
        return "CPF[ dado oculto ]";
    }
}
