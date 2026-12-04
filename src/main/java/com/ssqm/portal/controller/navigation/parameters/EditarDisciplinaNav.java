package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.interfaces.ParametroNavegacao;

public record EditarDisciplinaNav(String disciplinaId) implements ParametroNavegacao {
    public EditarDisciplinaNav {
        ValidadorParametro.validarString(disciplinaId, "disciplina", true);
    }
}
