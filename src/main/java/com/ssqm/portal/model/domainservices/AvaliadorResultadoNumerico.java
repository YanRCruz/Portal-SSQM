package com.ssqm.portal.model.domainservices;

import java.math.BigDecimal;

import com.ssqm.portal.model.entities.RegrasInstitucionais;
import com.ssqm.portal.model.enums.CriterioConclusaoMatricula;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.valueobjects.NotaNumerica;
import com.ssqm.portal.model.valueobjects.Percentual;
import com.ssqm.portal.model.valueobjects.ResultadoConclusaoMatricula;

public class AvaliadorResultadoNumerico implements AvaliadorResultadoFinal {

    @Override
    public ResultadoConclusaoMatricula avaliar(Nota notaDefinitiva, Percentual frequencia, boolean realizouProvaFinal, RegrasInstitucionais regras) {
        if (!(notaDefinitiva instanceof NotaNumerica)) {
            throw new IllegalArgumentException("A nota deve ser numérica.");
        }

        if (frequencia == null || regras == null) {
            throw new IllegalArgumentException("Os dados da avaliação não podem ser nulos.");
        }

        BigDecimal nota = ((NotaNumerica) notaDefinitiva).valor();
        boolean frequenciaMinima = frequencia.isMaiorOuIgualA(regras.getFrequenciaMinima());
        BigDecimal minima = realizouProvaFinal ? regras.getMediaMinimaFinal() : regras.getMediaAprovacaoDireta();
        boolean notaMinima = nota.compareTo(minima) >= 0;

        CriterioConclusaoMatricula criterio = realizouProvaFinal ? CriterioConclusaoMatricula.PROVA_FINAL : CriterioConclusaoMatricula.MEDIA;

        if (frequenciaMinima && notaMinima) {
            return ResultadoConclusaoMatricula.aprovar(criterio, notaDefinitiva, frequencia);
        }

        if (!frequenciaMinima && !notaMinima) {
            return ResultadoConclusaoMatricula.reprovarPorDesempenhoEFalta(notaDefinitiva, frequencia);
        }

        if (!frequenciaMinima) {
            return ResultadoConclusaoMatricula.reprovarPorFalta(notaDefinitiva, frequencia);
        }

        return ResultadoConclusaoMatricula.reprovarPorDesempenho(criterio, notaDefinitiva, frequencia);
    }
}