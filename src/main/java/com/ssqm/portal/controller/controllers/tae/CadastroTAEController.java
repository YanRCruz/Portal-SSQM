package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ControllerRedefinivel;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.parameters.EditarTAENav;

public class CadastroTAEController implements ControllerRedefinivel<EditarTAENav> {
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    private String TAEId;
    private boolean somenteLeitura;

    public CadastroTAEController(NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    @Override
    public void redefinirEstado() {
        TAEId = null;
        somenteLeitura = false;
    }

    @Override
    public Class<EditarTAENav> tipoParametro() {
        return EditarTAENav.class;
    }

    @Override
    public void aoReceberParametro(EditarTAENav parametro) {
        redefinirEstado();
        TAEId = parametro.TAEId();
        somenteLeitura = parametro.somenteLeitura();
    }
}
