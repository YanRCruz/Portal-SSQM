package com.ssqm.portal.model.valueobjects;

import java.util.Objects;

import com.ssqm.portal.model.enums.Conceito;
import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.interfaces.Nota;

public record NotaConceito(Conceito conceito) implements Nota {

    public NotaConceito {
        Objects.requireNonNull(conceito, "O conceito da nota não pode ser nulo.");
    }

    @Override
    public TipoSistemaAvaliacao getSistema() {
        return TipoSistemaAvaliacao.CONCEITO;
    }

    public Conceito getConceito() {
        return conceito;
    }
}