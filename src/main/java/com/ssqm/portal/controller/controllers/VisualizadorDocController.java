package com.ssqm.portal.controller.controllers;

import com.ssqm.portal.controller.navigation.interfaces.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.interfaces.NavegadorTelas;

public class VisualizadorDocController {
    private final NavegadorTelas navegador;
    private final ExibidorMensagem exibidor;

    public VisualizadorDocController(NavegadorTelas navegador, ExibidorMensagem exibidor) {
        this.navegador = navegador;
        this.exibidor = exibidor;
    }
}
