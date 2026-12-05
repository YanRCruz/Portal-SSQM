package com.ssqm.portal.controller.controllers.docente;

import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;
import com.ssqm.portal.controller.navigation.parameters.DetalheTurmaNav;

public class DetalheTurmaController implements ControllerParametrizado<DetalheTurmaNav> {
    private final NavegadorSubTelas navegadorSubTelas;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    private String turmaId;

    public DetalheTurmaController(NavegadorSubTelas navegadorSubTelas, NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    @Override
    public Class<DetalheTurmaNav> tipoParametro() {
        return DetalheTurmaNav.class;
    }

    @Override
    public void aoReceberParametro(DetalheTurmaNav parametro) {
        turmaId = parametro.turmaId();
    }
}
