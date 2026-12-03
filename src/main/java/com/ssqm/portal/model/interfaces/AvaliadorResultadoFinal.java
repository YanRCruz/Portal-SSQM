package com.ssqm.portal.model.interfaces;

import com.ssqm.portal.model.entities.RegrasInstitucionais;
import com.ssqm.portal.model.valueobjects.Frequencia;
import com.ssqm.portal.model.valueobjects.Nota;
import com.ssqm.portal.model.valueobjects.ResultadoConclusaoMatricula;

public interface AvaliadorResultadoFinal {
    ResultadoConclusaoMatricula avaliar(Nota notaDefinitiva,Frequencia frequencia,boolean realizouProvaFinal,RegrasInstitucionais regras);
}
