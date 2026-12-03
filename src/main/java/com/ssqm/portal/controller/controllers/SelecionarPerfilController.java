package com.ssqm.portal.controller.controllers;

import com.ssqm.portal.controller.navigation.enums.JanelaDestino;
import com.ssqm.portal.controller.navigation.enums.TelaDestino;
import com.ssqm.portal.controller.navigation.interfaces.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.interfaces.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.interfaces.NavegadorTelas;

public class SelecionarPerfilController {

    private final NavegadorTelas navegador;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    public SelecionarPerfilController(NavegadorTelas navegador, NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegador = navegador;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    public void entrarDiscente() {
        navegador.irParaTela(TelaDestino.DISCENTE_SHELL);
        encerrar();
    }
    public void entrarDocente(){
        navegador.irParaTela((TelaDestino.DOCENTE_SHELL));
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
