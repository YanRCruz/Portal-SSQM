package com.ssqm.portal.controller.controllers.discente;

import com.ssqm.portal.controller.navigation.navigators.ControllerRedefinivel;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;
import com.ssqm.portal.controller.navigation.parameters.BoletimPeriodoNav;

public class BoletimController implements ControllerRedefinivel<BoletimPeriodoNav> {
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;

    private String discenteId;
    private String periodoLetivo;

    public BoletimController(NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
    }

    public void alertarImpossibilidadeOperacao(IllegalStateException e) {
        exibidor.exibirErro("Erro ao tentar realizar uma operação!", "Contate o suporte.", e);
    }

    @Override
    public void redefinirEstado() {
        discenteId = null;
        periodoLetivo = null;
    }

    @Override
    public Class<BoletimPeriodoNav> tipoParametro() {
        return BoletimPeriodoNav.class;
    }

    @Override
    public void aoReceberParametro(BoletimPeriodoNav parametro) {
        redefinirEstado();
        discenteId = parametro.discenteId();
        periodoLetivo = parametro.periodoLetivo();
    }
}
