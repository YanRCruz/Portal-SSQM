package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;

public record LancamentoNotasNav(String turmaId, String codigoTurma) implements ParametroNavegacao {
    public LancamentoNotasNav {
        ValidadorParametro.validarString(turmaId, "turma", true);
        ValidadorParametro.validarString(codigoTurma, "código da turma", true);
    }
}
