package com.ssqm.portal.controller.session;

import com.ssqm.portal.model.dto.ContextoAcessoDTO;
import com.ssqm.portal.model.valueobjects.CPF;

import java.util.List;

public record SnapshotSessao(
        EstadoSessao estado, CPF usuarioCpf,
        String nomeUsuario,
        List<ContextoAcessoDTO> contextosDisponiveis,
        ContextoAcessoDTO contextoAtivo) {

    public SnapshotSessao {
        if (estado == null) {
            throw new IllegalArgumentException("O estado da sessão é obrigatório.");
        }

        contextosDisponiveis = (contextosDisponiveis == null) ? List.of() : List.copyOf(contextosDisponiveis);
    }

    public static SnapshotSessao deslogado() {
        return new SnapshotSessao(EstadoSessao.DESLOGADO, null, null, null, null);
    }
}
