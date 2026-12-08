package com.ssqm.portal.controller.session;

import java.util.List;
import java.util.Optional;

import com.ssqm.portal.model.dto.ContextoAcessoDTO;
import com.ssqm.portal.model.valueobjects.CPF;

public class SessaoUsuario {
    private SnapshotSessao snapshotSessao = SnapshotSessao.deslogado();

    public void iniciarSessaoAutenticada(CPF usuarioCpf, String nomeUsuario, List<ContextoAcessoDTO> contextos) {
        iniciarSessaoAutenticada(usuarioCpf, nomeUsuario, false, contextos);
    }

    public void iniciarSessaoAutenticada(CPF usuarioCpf, String nomeUsuario, boolean trocaSenhaPendente, List<ContextoAcessoDTO> contextos) {
        List<ContextoAcessoDTO> contextosImutaveis = (contextos == null) ? List.of() : List.copyOf(contextos);
        String nomeLimpo = (nomeUsuario == null) ? null : nomeUsuario.trim();

        if (trocaSenhaPendente) {
            this.snapshotSessao = new SnapshotSessao(EstadoSessao.AGUARDANDO_TROCA_SENHA,
                    usuarioCpf, nomeLimpo,
                    true, contextosImutaveis,
                    null);
        } else if (contextosImutaveis.size() == 1) {
            this.snapshotSessao = new SnapshotSessao(EstadoSessao.ATIVA,
                    usuarioCpf, nomeLimpo,
                    false, contextosImutaveis,
                    contextosImutaveis.get(0)
            );
        } else {
            this.snapshotSessao = new SnapshotSessao(EstadoSessao.AGUARDANDO_SELECAO_PERFIL,
                    usuarioCpf, nomeLimpo,
                    false, contextosImutaveis,
                    null
            );
        }
    }

    public void concluirTrocaSenhaObrigatoria() {
        SnapshotSessao atual = this.snapshotSessao;
        if (atual.estado() != EstadoSessao.AGUARDANDO_TROCA_SENHA) {
            throw new IllegalStateException("Sessao não está no modo de troca de senha");
        }

        List<ContextoAcessoDTO> contextos = atual.contextosDisponiveis();
        if (contextos.size() == 1) {
            this.snapshotSessao = new SnapshotSessao(EstadoSessao.ATIVA,
                    atual.usuarioCpf(), atual.nomeUsuario(),
                    false, contextos,
                    contextos.get(0)
            );
        } else {
            this.snapshotSessao = new SnapshotSessao(EstadoSessao.AGUARDANDO_SELECAO_PERFIL,
                    atual.usuarioCpf(), atual.nomeUsuario(),
                    false, contextos,
                    null);
        }
    }

    public void selecionarContexto(ContextoAcessoDTO escolhido) {
        SnapshotSessao atual = this.snapshotSessao;

        if (atual.estado() == EstadoSessao.DESLOGADO) {
            throw new IllegalStateException("O usuário dessa sessão está deslogado.");
        }

        if (atual.estado() == EstadoSessao.AGUARDANDO_TROCA_SENHA) {
            throw new IllegalStateException("O usuário não pode selecionar contextos enquanto troca a senha.");
        }

        this.snapshotSessao = new SnapshotSessao(EstadoSessao.ATIVA,
                atual.usuarioCpf(), atual.nomeUsuario(),
                false, atual.contextosDisponiveis(),
                escolhido
        );
    }

    public void reabrirSelecaoContexto() {
        SnapshotSessao atual = this.snapshotSessao;

        if (atual.estado() == EstadoSessao.DESLOGADO) {
            throw new IllegalStateException("Não há usuário ativo na sessão.");
        }

        if (atual.estado() == EstadoSessao.AGUARDANDO_TROCA_SENHA) {
            throw new IllegalStateException("O usuário não pode selecionar contextos enquanto troca a senha.");
        }

        this.snapshotSessao = new SnapshotSessao(EstadoSessao.AGUARDANDO_SELECAO_PERFIL,
                atual.usuarioCpf(), atual.nomeUsuario(),
                false, atual.contextosDisponiveis(),
                null
        );
    }

    public void encerrar() {
        this.snapshotSessao = SnapshotSessao.deslogado();
    }

    public SnapshotSessao getSnapshotSessao() {
        return this.snapshotSessao;
    }

    public EstadoSessao getEstadoSessao() {
        return this.snapshotSessao.estado();
    }

    public Optional<ContextoAcessoDTO> getContextoAtivo() {
        return Optional.ofNullable(this.snapshotSessao.contextoAtivo());
    }

    public boolean isTrocaSenhaPendente() {
        return this.snapshotSessao.trocaSenhaPendente();
    }

    public boolean isAtiva() {
        return this.snapshotSessao.estado() == EstadoSessao.ATIVA;
    }
}
