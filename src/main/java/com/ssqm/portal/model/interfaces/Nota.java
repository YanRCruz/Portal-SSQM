package com.ssqm.portal.model.interfaces;

import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
<<<<<<< Updated upstream
import com.ssqm.portal.model.valueobjects.NotaConceito;
import com.ssqm.portal.model.valueobjects.NotaNumerica;
=======
import com.ssqm.portal.model.valueobjects.NotaNumerica;
import com.ssqm.portal.model.valueobjects.NotaConceito;
>>>>>>> Stashed changes

public sealed interface Nota permits NotaNumerica, NotaConceito {
    TipoSistemaAvaliacao getSistema();
}
