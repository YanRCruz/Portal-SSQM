package com.ssqm.portal.model.valueobjects;

public record Email(String endereco) {

    public Email {
        if (endereco == null || endereco.trim().isEmpty()) {
            throw new IllegalArgumentException("O e-mail deve ser informado.");
        }
        endereco = endereco.trim();
        int arroba = endereco.indexOf('@');
        int ponto = endereco.lastIndexOf('.');
        if (arroba <= 0 || ponto <= arroba + 1 || ponto == endereco.length() - 1) {
            throw new IllegalArgumentException("E-mail inválido.");
        }
    }

    public String mascarado() {
        int arroba = endereco.indexOf('@');
        if (arroba <= 0 || arroba == endereco.length() - 1) {
            return "***";
        }
        return endereco.substring(0, 1) + "***" + endereco.substring(arroba);
    }

    @Override
    public String toString() {
        return "Email[ dado oculto ]";
    }
}
