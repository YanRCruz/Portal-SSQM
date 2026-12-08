package com.ssqm.portal.controller.controllers;

import java.util.List;

import com.ssqm.portal.controller.navigation.enums.JanelaDestino;
import com.ssqm.portal.controller.navigation.enums.TelaDestino;
import com.ssqm.portal.controller.navigation.interfaces.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.interfaces.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.interfaces.NavegadorTelas;
import com.ssqm.portal.controller.session.EstadoSessao;
import com.ssqm.portal.controller.session.SessaoUsuario;
import com.ssqm.portal.model.dto.ContextoAcessoDTO;
import com.ssqm.portal.model.enums.TipoPapel;
import com.ssqm.portal.service.AutenticacaoService;

public class SelecionarPerfilController {

    private final NavegadorTelas navegador;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;
    private final AutenticacaoService autenticacaoService;
    private final SessaoUsuario sessaoUsuario;

    public SelecionarPerfilController(
            NavegadorTelas navegador,
            NavegadorJanelas navegadorJanelas,
            ExibidorMensagem exibidor,
            AutenticacaoService autenticacaoService,
            SessaoUsuario sessaoUsuario) {
        if (navegador == null || navegadorJanelas == null || exibidor == null
                || autenticacaoService == null || sessaoUsuario == null) {
            throw new IllegalArgumentException("Os dados necessários para selecionar o perfil devem ser informados.");
        }
        this.navegador = navegador;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
        this.autenticacaoService = autenticacaoService;
        this.sessaoUsuario = sessaoUsuario;
    }

    public List<ContextoAcessoDTO> listarContextosDisponiveis() {
        EstadoSessao estado = sessaoUsuario.getEstadoSessao();
        if (estado == EstadoSessao.DESLOGADO || estado == EstadoSessao.AGUARDANDO_TROCA_SENHA) {
            throw new IllegalStateException("Não há contextos disponíveis para seleção neste momento.");
        }
        return List.copyOf(sessaoUsuario.getSnapshotSessao().contextosDisponiveis());
    }

    public void entrar(ContextoAcessoDTO contexto) {
        if (contexto == null) {
            alertarAusenciaPreenchimento();
            return;
        }

        try {
            autenticacaoService.trocarContextoSessao(contexto);
            navegadorJanelas.fecharJanela(JanelaDestino.SELECIONAR_PERFIL);
            abrirPortal(contexto);
        } catch (RuntimeException e) {
            exibidor.exibirAviso("Não foi possível selecionar o perfil", e.getMessage());
        }
    }

    public void encerrar() {
        autenticacaoService.encerrarSessao();
        navegadorJanelas.fecharJanela(JanelaDestino.SELECIONAR_PERFIL);
    }

    public void alertarAusenciaPreenchimento() {
        exibidor.exibirAviso("Perfil não selecionado", "Escolha um vínculo antes de clicar em entrar.");
    }

    private void abrirPortal(ContextoAcessoDTO contexto) {
        boolean abriu = false;
        if (contexto.tipoPapel() == TipoPapel.DISCENTE) {
            abriu = navegador.irParaTela(TelaDestino.DISCENTE_SHELL);
        } else if (contexto.tipoPapel() == TipoPapel.DOCENTE) {
            abriu = navegador.irParaTela(TelaDestino.DOCENTE_SHELL);
        } else if (contexto.tipoPapel() == TipoPapel.TAE) {
            abriu = navegador.irParaTela(TelaDestino.TAE_SHELL);
        }

        if (!abriu) {
            exibidor.exibirErro("Erro de navegação", "Não foi possível abrir o portal do perfil selecionado.");
        }
    }
}
