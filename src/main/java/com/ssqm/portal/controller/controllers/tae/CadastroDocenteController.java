package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ControllerRedefinivel;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.parameters.EditarDocenteNav;
import com.ssqm.portal.controller.navigation.parameters.EditarTAENav;

public class CadastroDocenteController implements ControllerRedefinivel<EditarDocenteNav> {
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    private String docenteId;
    private boolean somenteLeitura;

    public CadastroDocenteController(NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    @Override
    public void redefinirEstado() {
        docenteId = null;
        somenteLeitura = false;
    }

    @Override
    public Class<EditarDocenteNav> tipoParametro() {
        return EditarDocenteNav.class;
    }

    @Override
    public void aoReceberParametro(EditarDocenteNav parametro) {
        redefinirEstado();
        docenteId = parametro.docenteId();
        somenteLeitura = parametro.somenteLeitura();
    }
}
