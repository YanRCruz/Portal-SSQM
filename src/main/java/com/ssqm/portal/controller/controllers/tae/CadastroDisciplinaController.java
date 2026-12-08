package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ControllerRedefinivel;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.parameters.EditarDisciplinaNav;

public class CadastroDisciplinaController implements ControllerRedefinivel<EditarDisciplinaNav> {
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    private String disciplinaId;

    public CadastroDisciplinaController(NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    @Override
    public void redefinirEstado() {
        disciplinaId = null;
    }

    @Override
    public Class<EditarDisciplinaNav> tipoParametro() {
        return EditarDisciplinaNav.class;
    }

    @Override
    public void aoReceberParametro(EditarDisciplinaNav parametro) {
        redefinirEstado();
        disciplinaId = parametro.disciplinaId();
    }
}
