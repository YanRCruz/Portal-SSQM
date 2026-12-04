package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.interfaces.ParametroNavegacao;

public record BoletimPeriodoNav(String discenteId, String periodoLetivo) implements ParametroNavegacao {
    public BoletimPeriodoNav {
        ValidadorParametro.validarString(discenteId, "discente", true);
        ValidadorParametro.validarString(periodoLetivo, "Periodo letivo", false);
    }
}
