package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ControllerRedefinivel;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.parameters.EditarDiscenteNav;

public class CadastroDiscenteController implements ControllerRedefinivel<EditarDiscenteNav> {
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    private String discenteId;
    private boolean somenteLeitura;

    public CadastroDiscenteController(NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    @Override
    public void redefinirEstado() {
        discenteId = null;
        somenteLeitura = false;
    }

    @Override
    public Class<EditarDiscenteNav> tipoParametro() {
        return EditarDiscenteNav.class;
    }

    @Override
    public void aoReceberParametro(EditarDiscenteNav parametro) {
        redefinirEstado();
        this.discenteId = parametro.discenteId();
        this.somenteLeitura = parametro.somenteLeitura();
    }
}
