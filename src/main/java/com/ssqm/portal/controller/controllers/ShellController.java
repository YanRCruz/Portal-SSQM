package com.ssqm.portal.controller.controllers;

import com.ssqm.portal.controller.navigation.iointerfaces.TelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;

public abstract class ShellController {
    private final NavegadorTelas navegador;
    private final ExibidorMensagem exibidor;

    public ShellController(NavegadorTelas navegadorTelas, ExibidorMensagem exibidor) {
        this.navegador = navegadorTelas;
        this.exibidor = exibidor;
    }

    public NavegadorTelas getNavegador() {
        return navegador;
    }

    public ExibidorMensagem getExibidor() {
        return exibidor;
    }

    public void voltar() {
        if (exibidor.exibirConfirmacao("Deseja mesmo sair do portal?",
                "Clique em \"ok\" para confirmar.")) {
            // sessaoUsuario.encerrar aqui
            navegador.reiniciarHistoricoTelas(TelaDestino.LOGIN);
        }
    }
}
