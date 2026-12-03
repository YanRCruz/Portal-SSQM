package com.ssqm.portal.model.interfaces;

import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;

public sealed interface Nota permits NotaNumerica, NotaConceito {
    TipoSistemaAvaliacao getSistema();
}
