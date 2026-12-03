package com.ssqm.portal.model.interfaces;

import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.valueobjects.NotaConceito;
import com.ssqm.portal.model.valueobjects.NotaNumerica;

public sealed interface Nota permits NotaNumerica, NotaConceito {
    TipoSistemaAvaliacao getSistema();
}
