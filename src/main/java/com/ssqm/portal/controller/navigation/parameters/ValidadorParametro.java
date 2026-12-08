package com.ssqm.portal.controller.navigation.parameters;

public class ValidadorParametro {
    public static void validarString(String id, String nome, boolean isId) throws IllegalArgumentException {
        if (id == null || id.isBlank()) {
            String problema = (id == null) ? "null" : "vazia";
            if (isId) {
                throw new IllegalArgumentException("O id de " + nome + " não deve ser " + problema);
            } else {
                throw new IllegalArgumentException(nome + " não deve ser " + problema);
            }
        }
    }
}
