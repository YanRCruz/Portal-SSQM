package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.interfaces.ParametroNavegacao;

public record TipoProtocoloNav(String tipoSolicitacao, String turmaId) implements ParametroNavegacao {
    public TipoProtocoloNav {
        ValidadorParametro.validarString(tipoSolicitacao, "Tipo de solicitação ", false);
    }
}
