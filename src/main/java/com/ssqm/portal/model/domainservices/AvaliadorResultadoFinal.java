package com.ssqm.portal.model.domainservices;

import com.ssqm.portal.model.entities.RegrasInstitucionais;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.valueobjects.Percentual;
import com.ssqm.portal.model.valueobjects.ResultadoConclusaoMatricula;

public interface AvaliadorResultadoFinal {
    ResultadoConclusaoMatricula avaliar(
            Nota notaDefinitiva,
            Percentual frequencia,
            boolean realizouProvaFinal,
            RegrasInstitucionais regras);
}
