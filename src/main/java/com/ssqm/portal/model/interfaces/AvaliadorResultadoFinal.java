package com.ssqm.portal.model.interfaces;

import com.ssqm.portal.model.entities.RegrasInstitucionais;
import com.ssqm.portal.model.valueobjects.Percentual;
import com.ssqm.portal.model.valueobjects.Nota;
import com.ssqm.portal.model.valueobjects.ResultadoConclusaoMatricula;

public interface AvaliadorResultadoFinal {
    ResultadoConclusaoMatricula avaliar(Nota notaDefinitiva,Percentual frequencia,boolean realizouProvaFinal,RegrasInstitucionais regras);
}
