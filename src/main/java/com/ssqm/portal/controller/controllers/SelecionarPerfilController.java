package com.ssqm.portal.controller.controllers;

import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.iointerfaces.TelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;
import com.ssqm.portal.view.views.SelecionarPerfilView.TipoPerfil;

import java.util.List;

public class SelecionarPerfilController {
    private final NavegadorTelas navegador;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    // Já começa com DISCENTE e DOCENTE por padrão, mas pode ser alterado pelo LoginController
    private List<TipoPerfil> perfisDisponiveis = List.of(
            TipoPerfil.DISCENTE,
            TipoPerfil.DOCENTE
    );

    public SelecionarPerfilController(NavegadorTelas navegador, NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegador = navegador;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    public List<TipoPerfil> getPerfisDisponiveis() {
        return perfisDisponiveis;
    }

    public void setPerfisDisponiveis(List<TipoPerfil> perfisDisponiveis) {
        this.perfisDisponiveis = perfisDisponiveis;
    }

    public void entrarDiscente() {
        navegador.irParaTela(TelaDestino.DISCENTE_SHELL);
        encerrar();
    }

    public void entrarDocente() {
        navegador.irParaTela(TelaDestino.DOCENTE_SHELL);
        encerrar();
    }

    public void encerrar() {
        navegadorJanelas.fecharJanela(JanelaDestino.SELECIONAR_PERFIL);
    }

    public void informarIndisponibilidade() {
        exibidor.exibirInfo("Querida Samantha, perdoe-nos!", "B e C ainda estão desenvolvendo essa área!");
    }

    public void alertarAusenciaPreenchimento() {
        exibidor.exibirAviso("Querida Samantha, atenção!", "Antes de clicar em entrar, você deve escolher um perfil!");
    }
}
