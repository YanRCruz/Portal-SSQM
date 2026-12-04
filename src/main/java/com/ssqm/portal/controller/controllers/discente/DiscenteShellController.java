package com.ssqm.portal.controller.controllers.discente;

import com.ssqm.portal.controller.controllers.ShellController;
import com.ssqm.portal.controller.navigation.iointerfaces.SubTelaDiscenteDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;

public class DiscenteShellController extends ShellController {
    private final NavegadorTelas navegador;
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;

    public DiscenteShellController(NavegadorTelas navegador, NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        this.navegador = navegador;
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
    }

    public void voltar() {
        if (exibidor.exibirConfirmacao("Deseja mesmo fazer logout, Samantha? \uD83D\uDE14",
                "Gostamos muito de você em nosso sistema, você parece legal...")) {
            navegador.voltarTelaAnterior();
        }
    }

    public void acessarBoletim() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaDiscenteDestino.BOLETIM);
    }

    public void irParaHome() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaDiscenteDestino.DISCENTE_HOME);
    }

    public void telaInicial() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaDiscenteDestino.DISCENTE_HOME);
    }

   // public void cancelarMatriculaProf() {
       // navegadorJanelas.abrirJanela(JanelaDestino.CRIAR_TURMA, true);
   // }
    
    public void acessarHistorico(){
        navegadorSubTelas.mudarSubTelaCentral(SubTelaDiscenteDestino.HISTORICO);
    }
    public void acessarHorarios(){
        navegadorSubTelas.mudarSubTelaCentral(SubTelaDiscenteDestino.HORARIOS);
    }
    public void acessarMatricula(){
        navegadorSubTelas.mudarSubTelaCentral(SubTelaDiscenteDestino.MATRICULA);
    }
    public void acessarPerfil(){
        navegadorSubTelas.mudarSubTelaCentral(SubTelaDiscenteDestino.PERFIL_DISCENTE);
    }
    
    public void acessarProtocolos(){
        navegadorSubTelas.mudarSubTelaCentral(SubTelaDiscenteDestino.PROTOCOLO_DISCENTE);
    }
}
