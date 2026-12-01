package com.ssqm.portal.model.valueobjects;

public record Telefone(String numero, boolean nacional) {

    public Telefone {
        if (numero == null || numero.trim().isEmpty()) {
            throw new IllegalArgumentException("O telefone deve ser informado.");
        }
        numero = numero.trim();
    }

    public boolean isCelular() {
        String digitos = CPF.somenteDigitos(numero);
        return nacional && digitos.length() == 11 && digitos.charAt(2) == '9';
    }

    public String formatado() {
        String digitos = CPF.somenteDigitos(numero);
        if (!nacional) {
            return numero;
        }
        if (digitos.length() == 11) {
            return "(" + digitos.substring(0, 2) + ") "
                    + digitos.substring(2, 7) + "-" + digitos.substring(7, 11);
        }
        if (digitos.length() == 10) {
            return "(" + digitos.substring(0, 2) + ") "
                    + digitos.substring(2, 6) + "-" + digitos.substring(6, 10);
        }
        return numero;
    }

    @Override
    public String toString() {
        return "Telefone[ dado oculto ]";
    }
}
