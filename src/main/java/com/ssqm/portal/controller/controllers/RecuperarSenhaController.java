package com.ssqm.portal.controller.controllers;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;

public class RecuperarSenhaController {
    private final NavegadorTelas navegador;
    private final ExibidorMensagem exibidor;

    public RecuperarSenhaController(NavegadorTelas navegador, ExibidorMensagem exibidor) {
        this.navegador = navegador;
        this.exibidor = exibidor;
    }
}
