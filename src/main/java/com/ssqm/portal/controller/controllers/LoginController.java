package com.ssqm.portal.controller.controllers;

import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.iointerfaces.TelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;
import com.ssqm.portal.controller.session.SessaoUsuario;
import com.ssqm.portal.controller.session.SnapshotSessao;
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
        this.navegador = navegador;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
        this.autenticacaoService = autenticacaoService;
        this.sessaoUsuario = sessaoUsuario;
    }

    public void fazerLogin(String identificador, char[] senha) {
        if (identificador == null || identificador.isBlank() || senha == null || senha.length == 0) {
            exibidor.exibirAviso("Dados incompletos", "Informe seu CPF/e-mail e sua senha.");
            if (senha != null) {
                SecurityUtil.limparSenha(senha);
            }
            return;
        }

        try {
            SnapshotSessao snapshot = autenticacaoService.autenticar(new CredenciaisLoginDTO(identificador, senha));

            switch (snapshot.estado()) {
                case AGUARDANDO_TROCA_SENHA -> navegador.irParaTela(TelaDestino.RECUPERAR_SENHA);
                case AGUARDANDO_SELECAO_PERFIL -> navegadorJanelas.abrirJanela(JanelaDestino.SELECIONAR_PERFIL, true);
                case ATIVA -> abrirPortal(snapshot.contextoAtivo());
                default -> exibidor.exibirErro("Sessão inválida", "Não foi possível iniciar a sessão.");
            }
        } catch (RuntimeException e) {
            exibidor.exibirAviso("Falha no login", e.getMessage());
        } finally {
            SecurityUtil.limparSenha(senha);
        }
    }

    private void abrirPortal(ContextoAcessoDTO contexto) {
        if (contexto == null) {
            exibidor.exibirErro("Sessão inválida", "Nenhum contexto de acesso ativo foi encontrado.");
            return;
        }

        boolean abriu = switch (contexto.tipoPapel()) {
            case DISCENTE -> navegador.irParaTela(TelaDestino.DISCENTE_SHELL);
            case DOCENTE -> navegador.irParaTela(TelaDestino.DOCENTE_SHELL);
            case TAE -> navegador.irParaTela(TelaDestino.TAE_SHELL);
        };

        if (!abriu) {
            exibidor.exibirErro("Erro de navegação", "Não foi possível abrir o portal do perfil.");
        }
    }
}