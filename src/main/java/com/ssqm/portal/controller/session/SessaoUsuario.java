package com.ssqm.portal.controller.session;

import java.util.List;

public class SessaoUsuario {
    private EstadoSessao estado;
    private volatile SnapshotSessao snapshotSessao = new SnapshotSessao(EstadoSessao.DESLOGADO, null, null, false, List.of(), null);

    public synchronized void selecionarContexto() {
    }
}
