package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.interfaces.ParametroNavegacao;

public record MatrizCurricularNav(String cursoId, String matrizId) implements ParametroNavegacao {
    public MatrizCurricularNav {
        ValidadorParametro.validarString(cursoId, "curso", true);
    }

    public boolean isNovaMatriz() { // Aceita id null de matriz para criar uma nova
        return matrizId == null || matrizId.isBlank();
    }
}
