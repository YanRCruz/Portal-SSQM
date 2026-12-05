package com.ssqm.portal.controller.controllers;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;

public class TrocaSenhaObrigatoriaController {
    private final NavegadorTelas navegador;
    private final ExibidorMensagem exibidor;

    public TrocaSenhaObrigatoriaController(NavegadorTelas navegador, ExibidorMensagem exibidor) {
        this.navegador = navegador;
        this.exibidor = exibidor;
    }
}
