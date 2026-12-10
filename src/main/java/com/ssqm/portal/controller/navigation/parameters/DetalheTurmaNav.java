package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;

public record DetalheTurmaNav(String turmaId) implements ParametroNavegacao {
    public DetalheTurmaNav {
        ValidadorParametro.validarString(turmaId, "turma", true);
    }
}
