package com.ssqm.portal.controller.controllers.docente;

import com.ssqm.portal.controller.controllers.ShellController;
import com.ssqm.portal.controller.navigation.enums.JanelaDestino;
import com.ssqm.portal.controller.navigation.enums.SubTelaDocenteDestino;
import com.ssqm.portal.controller.navigation.interfaces.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.interfaces.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.interfaces.NavegadorSubTelas;
import com.ssqm.portal.controller.navigation.interfaces.NavegadorTelas;

public class DocenteShellController extends ShellController {
    private final NavegadorTelas navegador;
    private final NavegadorSubTelas subNavegador;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    public DocenteShellController(NavegadorTelas navegador, NavegadorSubTelas subNavegador,
            NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegador = navegador;
        this.subNavegador = subNavegador;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    public void voltar() {
        if (exibidor.exibirConfirmacao("Deseja mesmo fazer logout, Samantha? \uD83D\uDE14",
                "Gostamos muito de você em nosso sistema, você parece legal...")) {
            navegador.voltarTelaAnterior();
        }
    }

    public void telaInicial() {
        subNavegador.mudarSubTelaCentral(SubTelaDocenteDestino.DOCENTE_HOME);
    }

    public void irParaHome() {
        subNavegador.mudarSubTelaCentral(SubTelaDocenteDestino.DOCENTE_HOME);
    }

    // public void irParaAvisos(){
    // subNavegador.mudarSubTelaCentral(SubTelaDocenteDestino.AVISOS);
    // }
    public void irParaConteudo() {
        subNavegador.mudarSubTelaCentral(SubTelaDocenteDestino.CONTEUDO);
    }

    public void abrirLançamentoNotas() {
        navegadorJanelas.abrirJanela(JanelaDestino.LANCAMENTO_NOTAS, true);
    }

    public void irParaTurmas() {
        subNavegador.mudarSubTelaCentral(SubTelaDocenteDestino.TURMAS);
    }

    public void abrirLançamentoFreq() {
        navegadorJanelas.abrirJanela(JanelaDestino.LANCAMENTO_FREQUENCIA, true);
    }
}
