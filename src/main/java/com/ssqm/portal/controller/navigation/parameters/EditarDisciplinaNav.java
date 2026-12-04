package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;

public record EditarDisciplinaNav(String disciplinaId) implements ParametroNavegacao {
    public EditarDisciplinaNav {
        ValidadorParametro.validarString(disciplinaId, "disciplina", true);
    }
}
