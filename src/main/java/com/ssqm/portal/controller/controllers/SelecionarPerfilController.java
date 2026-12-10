package com.ssqm.portal.controller.controllers;

import java.util.List;

import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.iointerfaces.TelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;
import com.ssqm.portal.controller.session.SessaoUsuario;
import com.ssqm.portal.model.dto.ContextoAcessoDTO;
import com.ssqm.portal.model.enums.TipoPapel;
import com.ssqm.portal.service.AutenticacaoService;
import com.ssqm.portal.view.views.SelecionarPerfilView.TipoPerfil;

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
        this.navegador = navegador;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
        this.autenticacaoService = autenticacaoService;
        this.sessaoUsuario = sessaoUsuario;
    }

    public List<TipoPerfil> getPerfisDisponiveis() {
        List<ContextoAcessoDTO> contextos = sessaoUsuario.getSnapshotSessao().contextosDisponiveis();
        if (contextos == null || contextos.isEmpty()) {
            return List.of(TipoPerfil.DISCENTE, TipoPerfil.DOCENTE, TipoPerfil.TAE);
        }

        return contextos.stream()
                .map(c -> switch (c.tipoPapel()) {
                    case DISCENTE -> TipoPerfil.DISCENTE;
                    case DOCENTE -> TipoPerfil.DOCENTE;
                    case TAE -> TipoPerfil.TAE;
                })
                .distinct()
                .toList();
    }

    public void entrarDiscente() {
        selecionarEEntrar(TipoPapel.DISCENTE, TelaDestino.DISCENTE_SHELL);
    }

    public void entrarDocente() {
        selecionarEEntrar(TipoPapel.DOCENTE, TelaDestino.DOCENTE_SHELL);
    }

    public void entrarTAE() {
        selecionarEEntrar(TipoPapel.TAE, TelaDestino.TAE_SHELL);
    }

    private void selecionarEEntrar(TipoPapel papel, TelaDestino destino) {
        ContextoAcessoDTO contexto = sessaoUsuario.getSnapshotSessao().contextosDisponiveis().stream()
                .filter(c -> c.tipoPapel() == papel)
                .findFirst()
                .orElse(null);

        if (contexto == null) {
            exibidor.exibirAviso("Perfil indisponível", "Você não possui vínculo ativo para este perfil.");
            return;
        }

        autenticacaoService.selecionarContexto(contexto);
        navegador.irParaTela(destino);
        encerrar();
    }

    public void encerrar() {
        navegadorJanelas.fecharJanela(JanelaDestino.SELECIONAR_PERFIL);
    }

    public void alertarAusenciaPreenchimento() {
        exibidor.exibirAviso("Caro usuario, atenção!", "Antes de clicar em entrar, você deve escolher um perfil!");
    }
}