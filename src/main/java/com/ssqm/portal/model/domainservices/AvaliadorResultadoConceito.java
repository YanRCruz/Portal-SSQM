package com.ssqm.portal.model.domainservices;

import com.ssqm.portal.model.entities.RegrasInstitucionais;
import com.ssqm.portal.model.valueobjects.Percentual;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.valueobjects.NotaConceito;
import com.ssqm.portal.model.valueobjects.ResultadoConclusaoMatricula;


import java.math.BigDecimal;

public class AvaliadorResultadoConceito implements AvaliadorResultadoFinal {

    @Override
    public ResultadoConclusaoMatricula avaliar(Nota notaDefinitiva, Percentual frequencia, boolean realizouProvaFinal, RegrasInstituicionais regras){

        if (notaDefinitiva == null) {
            throw new IllegalArgumentException("A nota definitiva não pode ser nula.");
        }
        if (!(notaDefinitiva instanceof NotaConceito)) {
            throw new IllegalArgumentException("A nota deve ser um conceito.");
        }
        if (regras == null) {
            throw new IllegalArgumentException("As regras institucionais não podem ser nulas.");
        }

        NotaConceito notaConceito = (NotaConceito) notaDefinitiva;
        BigDecimal notaNumerica = null;

        throw new UnsupportedOperationException("A conversão conceito -> BigDecimal e a criação de ResultadoConclusaoMatricula dependem das assinaturas completas de ConversaoConceitoNum e ResultadoConclusaoMatricula.");
    }
}
