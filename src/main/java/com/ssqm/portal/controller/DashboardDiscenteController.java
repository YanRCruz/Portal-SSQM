package com.ssqm.portal.controller;

import com.ssqm.portal.util.GerenciadorCenas;
import javafx.fxml.FXML;

public class DashboardDiscenteController extends DashboardController {

    @FXML
    private void onVoltarButtonClick() {
        GerenciadorCenas.getGerenciadorUnico().voltarTelaAnterior();
    }

    @Override
    public void initialize() {

    }
}
