package com.ssqm.portal.model.dto;

import java.util.Arrays;

public record CredenciaisLoginDTO(String identificador, char[] senha) { // O char[] é uma recomendação oficial da Oracle.

    public CredenciaisLoginDTO {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException("O identificador é obrigatório.");
        }

        if (senha == null || senha.length == 0) {
            throw new IllegalArgumentException("A senha é obrigatório.");
        }

        identificador = identificador.trim();
    }

    public void limparSenha() {
        Arrays.fill(senha, '\0');
    }
}
