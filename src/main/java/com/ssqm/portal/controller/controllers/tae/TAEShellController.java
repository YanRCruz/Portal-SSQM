package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.controllers.ShellController;
import com.ssqm.portal.controller.navigation.iointerfaces.SubTelaTAEDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;

public class TAEShellController extends ShellController {
    private final NavegadorSubTelas navegadorSubTelas;

    public TAEShellController(NavegadorTelas navegador, NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        super(navegador, exibidor);
        this.navegadorSubTelas = navegadorSubTelas;
    }

    public void telaInicial() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaTAEDestino.PERFIL_TAE);
    }

    public void acessarPerfil() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaTAEDestino.PERFIL_TAE);
    }

    public void acessarCalendarioAcademico() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaTAEDestino.CALENDARIO_ACADEMICO);
    }

    public void acessarGestaoCursos() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaTAEDestino.GESTAO_CURSOS);
    }

    public void acessarGestaoDiscentes() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaTAEDestino.GESTAO_DISCENTES);
    }

    public void acessarGestaoDocentes() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaTAEDestino.GESTAO_DOCENTES);
    }

    public void acessarGestaoTAEs() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaTAEDestino.GESTAO_TAES);
    }

    public void acessarOfertaTurmas() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaTAEDestino.OFERTA_TURMAS);
    }

    public void acessarProtocolos() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaTAEDestino.PROTOCOLO);
    }

    public void acessarRelatorios() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaTAEDestino.RELATORIOS);
    }
}