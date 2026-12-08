package com.ssqm.portal.controller.controllers;

import com.ssqm.portal.controller.navigation.enums.JanelaDestino;
import com.ssqm.portal.controller.navigation.enums.TelaDestino;
import com.ssqm.portal.controller.navigation.interfaces.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.interfaces.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.interfaces.NavegadorTelas;
import com.ssqm.portal.controller.session.EstadoSessao;
import com.ssqm.portal.controller.session.SessaoUsuario;
import com.ssqm.portal.model.dto.ContextoAcessoDTO;
import com.ssqm.portal.model.dto.CredenciaisLoginDTO;
import com.ssqm.portal.model.enums.TipoPapel;
import com.ssqm.portal.service.AutenticacaoService;
import com.ssqm.portal.util.SecurityUtil;

public class LoginController {

    private final NavegadorTelas navegador;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;
    private final AutenticacaoService autenticacaoService;
    private final SessaoUsuario sessaoUsuario;

    public LoginController(
            NavegadorTelas navegador,
            NavegadorJanelas navegadorJanelas,
            ExibidorMensagem exibidor,
            AutenticacaoService autenticacaoService,
            SessaoUsuario sessaoUsuario) {
        if (navegador == null || navegadorJanelas == null || exibidor == null
                || autenticacaoService == null || sessaoUsuario == null) {
            throw new IllegalArgumentException("Os dados necessários para o login devem ser informados.");
        }
        this.navegador = navegador;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
        this.autenticacaoService = autenticacaoService;
        this.sessaoUsuario = sessaoUsuario;
    }

    public void fazerLogin(String identificador, char[] senha) {
        if (senha == null) {
            exibidor.exibirAviso("Dados incompletos", "Informe seu CPF ou e-mail e sua senha.");
            return;
        }

        try {
            CredenciaisLoginDTO credenciais = new CredenciaisLoginDTO(identificador, senha);
            autenticacaoService.autenticar(credenciais);

            EstadoSessao estado = sessaoUsuario.getEstadoSessao();
            if (estado == EstadoSessao.AGUARDANDO_TROCA_SENHA) {
                navegador.irParaTela(TelaDestino.RECUPERAR_SENHA);
                return;
            }

            if (estado == EstadoSessao.AGUARDANDO_SELECAO_PERFIL) {
                navegadorJanelas.abrirJanela(JanelaDestino.SELECIONAR_PERFIL, true);
                return;
            }

            if (estado == EstadoSessao.ATIVA) {
                ContextoAcessoDTO contexto = sessaoUsuario.getContextoAtivo().orElse(null);
                abrirPortal(contexto);
            }
        } catch (RuntimeException e) {
            exibidor.exibirAviso("Não foi possível entrar", e.getMessage());
        } finally {
            SecurityUtil.limparSenha(senha);
        }
    }

    public void esqueciMinhaSenha() {
        exibidor.exibirInfo(
                "Recuperação de senha",
                "Para recuperar o acesso, solicite à secretaria um procedimento de redefinição de senha.");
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
