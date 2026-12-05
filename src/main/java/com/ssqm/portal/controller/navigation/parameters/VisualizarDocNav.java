package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;
import com.ssqm.portal.model.enums.TipoDoc;

public record VisualizarDocNav(TipoDoc tipoDoc, String referenciaId) implements ParametroNavegacao {
    public VisualizarDocNav {
        if (tipoDoc == null) {
            throw new IllegalArgumentException("Tipo de documento não pode ser null");
        }
        ValidadorParametro.validarString(referenciaId, "referencia do documento", true);
    }
}
