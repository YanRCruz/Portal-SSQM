package com.ssqm.portal.controller.discente;

import com.ssqm.portal.controller.ShellController;
import com.ssqm.portal.util.GerenciadorCenas;
import javafx.fxml.FXML;

public class DiscenteShellController extends ShellController {

    @FXML
    private void onVoltarButtonClick() {
        GerenciadorCenas.getGerenciadorUnico().voltarTelaAnterior();
    }

    @Override
    public void initialize() {

    }
}
