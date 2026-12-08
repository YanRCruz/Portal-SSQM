package com.ssqm.portal.controller.session;

import java.util.List;

import com.ssqm.portal.model.dto.ContextoAcessoDTO;
import com.ssqm.portal.model.valueobjects.CPF;

public record SnapshotSessao(
        EstadoSessao estado, CPF usuarioCpf,
        String nomeUsuario, boolean trocaSenhaPendente,
        List<ContextoAcessoDTO> contextosDisponiveis,
        ContextoAcessoDTO contextoAtivo) {

    public SnapshotSessao {
        if (estado == null) {
            throw new IllegalArgumentException("O estado da sessão é obrigatório.");
        }

        contextosDisponiveis = (contextosDisponiveis == null) ? List.of() : List.copyOf(contextosDisponiveis);

        switch (estado()) {
            case DESLOGADO:
                if (trocaSenhaPendente || usuarioCpf != null || (nomeUsuario != null && !nomeUsuario.isBlank()) || contextoAtivo != null || !contextosDisponiveis.isEmpty()) {
                    throw new IllegalArgumentException("Sessão deslogada não pode conter pendências, usuários nem contextos.");
                }
                break;

            case AGUARDANDO_TROCA_SENHA:
                if (!trocaSenhaPendente) {
                    throw new IllegalArgumentException("O estado AGUARDANDO_TROCA_SENHA exige troca de senha.");
                }

                if (usuarioCpf == null || nomeUsuario == null || nomeUsuario.isBlank()) {
                    throw new IllegalArgumentException("Usuário autenticado é obrigatório para mudar a senha.");
                }

                if (contextosDisponiveis.isEmpty()) {
                    throw new IllegalArgumentException("É necessário ao menos um vínculo para a troca de senha.");
                }

                if (contextoAtivo != null) {
                    throw new IllegalArgumentException("Não pode haver contexto ativo durante a troca de senha.");
                }
                break;

            case AGUARDANDO_SELECAO_PERFIL:
                if (trocaSenhaPendente) {
                    throw new IllegalArgumentException("O estado AGUARDANDO_SELECAO_PERFIL exige que não haja troca de senha pendente.");
                }

                if (usuarioCpf == null || nomeUsuario == null || nomeUsuario.isBlank()) {
                    throw new IllegalArgumentException("Usuário autenticado é obrigatório para escolher o perfil.");
                }

                if (contextosDisponiveis.isEmpty()) {
                    throw new IllegalArgumentException("É necessário ao menos um vínculo para a seleção.");
                }

                if (contextoAtivo != null) {
                    throw new IllegalArgumentException("Não pode haver contexto ativo antes da seleção.");
                }
                break;
            case ATIVA:
                if (trocaSenhaPendente) {
                    throw new IllegalArgumentException("Não pode haver sessão ativa com pendência de senha.");
                }

                if (usuarioCpf == null || nomeUsuario == null || nomeUsuario.isBlank()) {
                    throw new IllegalArgumentException("Usuário é obrigatório na sessão ATIVA.");
                }

                if (contextoAtivo == null) {
                    throw new IllegalArgumentException("O contexto ativo não pode ser null.");
                }

                if (!contextosDisponiveis.contains(contextoAtivo)) {
                    throw new SecurityException("O contexto ativo deve constar nos contextos disponíveis.");
                }
                break;
            default:
                throw new IllegalArgumentException("Estado de sessão inválido.");
        }
    }

    public static SnapshotSessao deslogado() {
        return new SnapshotSessao(EstadoSessao.DESLOGADO, null, null, false, null, null);
    }
}
