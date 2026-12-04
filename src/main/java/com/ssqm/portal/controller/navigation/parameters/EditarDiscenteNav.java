package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.interfaces.ParametroNavegacao;

public record EditarDiscenteNav(String discenteId, boolean somenteLeitura) implements ParametroNavegacao {
    public EditarDiscenteNav {
        ValidadorParametro.validarString(discenteId, "discente", true);
    }
}
