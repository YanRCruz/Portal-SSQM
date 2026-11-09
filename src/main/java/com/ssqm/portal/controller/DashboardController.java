package com.ssqm.portal.controller;

import com.ssqm.portal.util.GerenciadorTelas;
import javafx.fxml.FXML;

public class DashboardController {

    @FXML
    private void onVoltarButtonClick() {
        GerenciadorTelas.getGerenciadorUnico().voltarTelaAnterior();
    }

}
