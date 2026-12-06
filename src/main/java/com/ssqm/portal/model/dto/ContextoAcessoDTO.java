package com.ssqm.portal.model.dto;

import com.ssqm.portal.model.enums.PerfilAcesso;
import com.ssqm.portal.model.enums.TipoPapel;

public record ContextoAcessoDTO(String papelId, TipoPapel tipoPapel, PerfilAcesso permissao,
                                String unidadeId, String nomeUnidade, String rotuloExibicao) {


    public ContextoAcessoDTO {
        validarString(papelId, "id do papel institucional");
        validarString(unidadeId, "id da unidade institucional");
        validarString(nomeUnidade, "nome da unidade");
        validarString(rotuloExibicao, "rótulo de exibição");

        if (tipoPapel == null) {
            throw new IllegalArgumentException("O tipo de papel não pode ser null");
        }

        if (permissao == null) {
            throw new IllegalArgumentException("O perfil de acesso não pode ser null");
        }

        papelId = papelId.trim();
        unidadeId = unidadeId.trim();
        nomeUnidade = nomeUnidade.trim();
        rotuloExibicao = rotuloExibicao.trim();
    }

    @Override
    public String toString() {
        return rotuloExibicao;
    }

    private static void validarString(String valor, String nome) {
        if (valor == null) {
            throw new IllegalArgumentException("O valor de " + nome + " não pode ser null.");
        }

        if (valor.isBlank()) {
            throw new IllegalArgumentException("O valor de " + nome + " não pode ser vazio.");
        }
    }
}
