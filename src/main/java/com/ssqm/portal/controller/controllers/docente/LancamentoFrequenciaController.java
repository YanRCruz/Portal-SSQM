package com.ssqm.portal.controller.controllers.docente;

import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.parameters.LancamentoFrequenciaNav;

public class LancamentoFrequenciaController implements ControllerParametrizado<LancamentoFrequenciaNav> {
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    private String turmaId, codigoTurma;

    public LancamentoFrequenciaController(NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    @Override
    public Class<LancamentoFrequenciaNav> tipoParametro() {
        return LancamentoFrequenciaNav.class;
    }

    @Override
    public void aoReceberParametro(LancamentoFrequenciaNav parametro) {
        turmaId = parametro.turmaId();
        codigoTurma = parametro.codigoTurma();
    }
}
