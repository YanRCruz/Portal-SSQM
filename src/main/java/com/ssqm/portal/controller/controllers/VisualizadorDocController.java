package com.ssqm.portal.controller.controllers;

import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;
import com.ssqm.portal.controller.navigation.parameters.VisualizarDocNav;
import com.ssqm.portal.model.enums.TipoDoc;

public class VisualizadorDocController implements ControllerParametrizado<VisualizarDocNav> {
    private final NavegadorTelas navegador;
    private final ExibidorMensagem exibidor;

    private TipoDoc tipoDoc;
    private String referenciaId;

    public VisualizadorDocController(NavegadorTelas navegador, ExibidorMensagem exibidor) {
        this.navegador = navegador;
        this.exibidor = exibidor;
    }

    @Override
    public Class<VisualizarDocNav> tipoParametro() {
        return VisualizarDocNav.class;
    }

    @Override
    public void aoReceberParametro(VisualizarDocNav parametro) {
        tipoDoc = parametro.tipoDoc();
        referenciaId = parametro.referenciaId();
    }
}
