package com.ssqm.portal.controller.controllers.discente;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;
import com.ssqm.portal.controller.session.SessaoUsuario;
import com.ssqm.portal.service.PapelInstitucionalService;
import com.ssqm.portal.service.UsuarioService;

public class DiscenteHomeController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;
    private final SessaoUsuario sessaoUsuario;
    private final UsuarioService usuarioService;
    private final PapelInstitucionalService papelInstitucionalService;

    public DiscenteHomeController(NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor, SessaoUsuario sessaoUsuario, UsuarioService usuarioService, PapelInstitucionalService papelInstitucionalService) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
        this.sessaoUsuario = sessaoUsuario;
        this.usuarioService = usuarioService;
        this.papelInstitucionalService = papelInstitucionalService;
    }

    public String mensagemInicial() {

        return "Olá, " + usuarioService.buscarPorCpf(sessaoUsuario.getSnapshotSessao().usuarioCpf()).get().getNomeExibir() + "! - " +
                sessaoUsuario.getContextoAtivo().get().nomeUnidade() + " | " + " Semestre " + "2026.2";
    }
}
