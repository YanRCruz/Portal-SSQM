package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ControllerRedefinivel;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.parameters.MatrizCurricularNav;

public class MatrizCurricularController implements ControllerRedefinivel<MatrizCurricularNav> {
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    private String cursoId, matrizId;

    public MatrizCurricularController(NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    @Override
    public void redefinirEstado() {
        cursoId = null;
        matrizId = null;
    }

    @Override
    public Class<MatrizCurricularNav> tipoParametro() {
        return MatrizCurricularNav.class;
    }

    @Override
    public void aoReceberParametro(MatrizCurricularNav parametro) {
        redefinirEstado();
        cursoId = parametro.cursoId();
        matrizId = parametro.matrizId();
    }
}
