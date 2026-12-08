package com.ssqm.portal.model.valueobjects;

import java.util.Objects;
import java.util.Set;

public record ResultadoIntegralizacao(
        boolean podeFormar,
        Set<String> obrigatoriasPendentesIds,
        boolean cargaHorariaSuficiente,
        boolean tccPendente,
        boolean prazoEstourado) {

    public ResultadoIntegralizacao {
        obrigatoriasPendentesIds = Set.copyOf(Objects.requireNonNull(obrigatoriasPendentesIds));
    }
}