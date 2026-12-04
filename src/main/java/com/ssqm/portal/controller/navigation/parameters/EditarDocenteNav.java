package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;

public record EditarDocenteNav(String docenteId, boolean somenteLeitura) implements ParametroNavegacao {
    public EditarDocenteNav {
        ValidadorParametro.validarString(docenteId, "docente", true);
    }
}
