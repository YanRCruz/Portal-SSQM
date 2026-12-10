package com.ssqm.portal.model.valueobjects;

import com.ssqm.portal.model.interfaces.OrigemAproveitamento;
import java.util.Objects;
import java.util.Set;

public record OrigemInterna(Set<String> disciplinasSubstitutivasIds) implements OrigemAproveitamento {

    public OrigemInterna {
        disciplinasSubstitutivasIds = Set.copyOf(Objects.requireNonNull(disciplinasSubstitutivasIds));

        if (disciplinasSubstitutivasIds.isEmpty()) {
            throw new IllegalArgumentException("Informe disciplinas substitutivas.");
        }
    }
}