package com.ssqm.portal.service;

import com.ssqm.portal.controller.session.EstadoSessao;
import com.ssqm.portal.controller.session.SessaoUsuario;

public class AutorizacaoService {
    private final SessaoUsuario sessaoUsuario;

    public AutorizacaoService(SessaoUsuario sessaoUsuario) {
        if (sessaoUsuario == null) {
            throw new IllegalArgumentException("SessaoUsuario não pode ser nula.");
        }
        this.sessaoUsuario = sessaoUsuario;
    }

    public void exigirSessaoAtiva() {
        if (sessaoUsuario.getSnapshotSessao().estado() == EstadoSessao.DESLOGADO) {
            throw new IllegalStateException("É necessário estar autenticado para realizar esta operação.");
        }
    }
}