package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;

public class CriarTurmaController {
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    public CriarTurmaController(NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    public void avisarAusenciaPreenchimento() {
        exibidor.exibirAviso("Preencha o campo primeiro!", "Isso é necessário para sabermos quem desmatricular...");
    }

    public boolean validarDesmatricula(String texto) {
        if (texto.trim().equalsIgnoreCase("Abano") || texto.trim().equalsIgnoreCase("Aleque")) {
            return true;
        }

        return false;
    }
}
