package com.ssqm.portal.controller.session;

import com.ssqm.portal.model.dto.ContextoAcessoDTO;

import java.util.List;

public record SnapshotSessao(
        EstadoSessao estado, String usuarioId,
        String nomeUsuario, boolean trocaSenhaPendente,
        List<ContextoAcessoDTO> contextosDisponiveis,
        ContextoAcessoDTO contextoAtivo) {}
