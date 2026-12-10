package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;

public record EditarTAENav(String TAEId, boolean somenteLeitura) implements ParametroNavegacao {
    public EditarTAENav {
        ValidadorParametro.validarString(TAEId, "técnico", true);
    }
}
