package com.ssqm.portal.controller.controllers.docente;

import com.ssqm.portal.controller.controllers.ShellController;
import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.iointerfaces.SubTelaDocenteDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;

public class DocenteShellController extends ShellController {
    private final NavegadorSubTelas subNavegador;
    private final NavegadorJanelas navegadorJanelas;

    public DocenteShellController(NavegadorTelas navegador, NavegadorSubTelas subNavegador,
            NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        super(navegador, exibidor);
        this.subNavegador = subNavegador;
        this.navegadorJanelas = navegadorJanelas;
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

    public void abrirLancamentoNotas() {
        navegadorJanelas.abrirJanela(JanelaDestino.LANCAMENTO_NOTAS, true);
    }

    public void irParaTurmas() {
        subNavegador.mudarSubTelaCentral(SubTelaDocenteDestino.TURMAS);
    }

    public void abrirLancamentoFreq() {
        navegadorJanelas.abrirJanela(JanelaDestino.LANCAMENTO_FREQUENCIA, true);
    }
    public void irParaAvisos(){
        subNavegador.mudarSubTelaCentral(SubTelaDocenteDestino.AVISOS);
    }
    public void irParaPerfilDocente(){
        subNavegador.mudarSubTelaCentral(SubTelaDocenteDestino.PERFIL_DOCENTE);
    }
}
