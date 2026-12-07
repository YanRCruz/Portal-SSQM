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

    private List<TipoPerfil> perfisDisponiveis = List.of(
            TipoPerfil.DISCENTE,
            TipoPerfil.DOCENTE,
            TipoPerfil.TAE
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
    public void entrarTAE(){
        navegador.irParaTela(TelaDestino.TAE_SHELL);
        encerrar();
    }

    public void encerrar() {
        navegadorJanelas.fecharJanela(JanelaDestino.SELECIONAR_PERFIL);
    }

    public void alertarAusenciaPreenchimento() {
        exibidor.exibirAviso("Caro usuario, atenção!", "Antes de clicar em entrar, você deve escolher um perfil!");
    }
}
