package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.interfaces.ParametroNavegacao;

public record VisualizarDocNav(String tituloDoc, String tipoDoc, String referenciaId) implements ParametroNavegacao {
    public VisualizarDocNav {
        ValidadorParametro.validarString(tituloDoc, "Titulo do documento", false);
        ValidadorParametro.validarString(tipoDoc, "Tipo do documento", false);
        ValidadorParametro.validarString(referenciaId, "referencia do documento", true);
    }
}
