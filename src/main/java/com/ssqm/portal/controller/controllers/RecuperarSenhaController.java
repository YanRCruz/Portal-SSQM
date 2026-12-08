package com.ssqm.portal.controller.controllers;

import java.util.Arrays;

import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.iointerfaces.TelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;
import com.ssqm.portal.controller.session.EstadoSessao;
import com.ssqm.portal.controller.session.SessaoUsuario;
import com.ssqm.portal.model.dto.ContextoAcessoDTO;
import com.ssqm.portal.model.enums.TipoPapel;
import com.ssqm.portal.service.AutenticacaoService;
import com.ssqm.portal.util.SecurityUtil;

public class RecuperarSenhaController {

    private final NavegadorTelas navegador;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;
    private final AutenticacaoService autenticacaoService;
    private final SessaoUsuario sessaoUsuario;

    public RecuperarSenhaController(
            NavegadorTelas navegador,
            NavegadorJanelas navegadorJanelas,
            ExibidorMensagem exibidor,
            AutenticacaoService autenticacaoService,
            SessaoUsuario sessaoUsuario) {
        if (navegador == null || navegadorJanelas == null || exibidor == null
                || autenticacaoService == null || sessaoUsuario == null) {
            throw new IllegalArgumentException("Os dados necessários para a troca de senha devem ser informados.");
        }
        this.navegador = navegador;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
        this.autenticacaoService = autenticacaoService;
        this.sessaoUsuario = sessaoUsuario;
    }

    public void redefinirSenhaObrigatoria(char[] novaSenha, char[] confirmacao) {
        if (novaSenha == null || confirmacao == null) {
            exibidor.exibirAviso("Dados incompletos", "Informe e confirme a nova senha.");
            return;
        }

        try {
            if (!Arrays.equals(novaSenha, confirmacao)) {
                exibidor.exibirAviso("Senhas diferentes", "A confirmação deve ser igual à nova senha.");
                return;
            }

            if (sessaoUsuario.getEstadoSessao() != EstadoSessao.AGUARDANDO_TROCA_SENHA) {
                exibidor.exibirAviso("Sessão inválida", "Não há troca obrigatória de senha pendente.");
                return;
            }

            autenticacaoService.redefinirSenhaObrigatoria(
                    sessaoUsuario.getSnapshotSessao().usuarioCpf(), novaSenha);

            if (sessaoUsuario.getEstadoSessao() == EstadoSessao.AGUARDANDO_SELECAO_PERFIL) {
                navegadorJanelas.abrirJanela(JanelaDestino.SELECIONAR_PERFIL, true);
            } else if (sessaoUsuario.getEstadoSessao() == EstadoSessao.ATIVA) {
                abrirPortal(sessaoUsuario.getContextoAtivo().orElse(null));
            }
        } catch (RuntimeException e) {
            exibidor.exibirAviso("Não foi possível alterar a senha", e.getMessage());
        } finally {
            SecurityUtil.limparSenha(novaSenha, confirmacao);
        }
    }

    public void cancelar() {
        autenticacaoService.encerrarSessao();
        navegador.irParaTela(TelaDestino.LOGIN);
    }

    private void abrirPortal(ContextoAcessoDTO contexto) {
        if (contexto == null) {
            exibidor.exibirErro("Sessão inválida", "Não foi possível identificar o perfil ativo.");
            return;
        }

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
