package com.ssqm.portal.model.dto;

import com.ssqm.portal.model.valueobjects.CPF;
import com.ssqm.portal.util.SecurityUtil;

import java.util.Arrays;

public record AlteracaoSenhaDTO(CPF usuarioCpf, char[] senhaAtual, char[] novaSenha) {
    public AlteracaoSenhaDTO {
        verificarNulidade(usuarioCpf, "O CPF do usuário");
        verificarNulidade(senhaAtual, "A senha atual");
        verificarNulidade(novaSenha, "A nova senha");

        if (senhaAtual.length == 0) {
            throw new IllegalArgumentException("A senha atual não pode ser vazia");
        }

        if (novaSenha.length == 0) {
            throw new IllegalArgumentException("A nova senha não pode ser vazia");
        }

        if (Arrays.equals(senhaAtual, novaSenha)) {
            throw new IllegalArgumentException("A nova senha e a senha antiga não podem ser iguais.");
        }
    }

    public void limparSenhas() {
        SecurityUtil.limparSenha(senhaAtual, novaSenha);
    }

    private void verificarNulidade(Object o, String nome) {
        if (o == null) {
            throw new IllegalArgumentException(nome + " não pode ser null.");
        }
    }

    @Override
    public String toString() {
        return "AlteracaoSenhaDTO[usuarioCpf: " + usuarioCpf.mascarado() + "]";
    }
}
