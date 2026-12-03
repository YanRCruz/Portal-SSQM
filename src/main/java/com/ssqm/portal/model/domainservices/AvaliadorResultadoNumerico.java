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
    public ResultadoConclusaoMatricula avaliar(
            Nota notaDefinitiva,
            Percentual frequencia,
            boolean realizouProvaFinal,
            RegrasInstitucionais regras) {

        if (notaDefinitiva == null) {
            throw new IllegalArgumentException("A nota definitiva não pode ser nula.");
        }

        if (!(notaDefinitiva instanceof NotaNumerica)) {
            throw new IllegalArgumentException("A nota deve ser numérica.");
        }

        if (frequencia == null) {
            throw new IllegalArgumentException("A frequência não pode ser nula.");
        }

        if (regras == null) {
            throw new IllegalArgumentException("As regras institucionais não podem ser nulas.");
        }

        NotaNumerica notaNumerica = (NotaNumerica) notaDefinitiva;
        BigDecimal nota = notaNumerica.valor();

        boolean possuiFrequenciaMinima = frequencia.isMaiorOuIgualA(regras.getFrequenciaMinima());

        BigDecimal mediaMinima = realizouProvaFinal ? regras.getMediaMinimaFinal() : regras.getMediaAprovacaoDireta();

        boolean possuiNotaMinima = nota.compareTo(mediaMinima) >= 0;

        if (possuiFrequenciaMinima && possuiNotaMinima) {
            CriterioConclusaoMatricula criterio = realizouProvaFinal ? CriterioConclusaoMatricula.PROVA_FINAL : CriterioConclusaoMatricula.MEDIA;

            return ResultadoConclusaoMatricula.aprovar(criterio, notaDefinitiva, frequencia);
        }

        if (!possuiFrequenciaMinima && !possuiNotaMinima) {
            return ResultadoConclusaoMatricula.reprovarPorDesempenhoEFalta(notaDefinitiva,frequencia);
        }

        if (!possuiFrequenciaMinima) {
            return ResultadoConclusaoMatricula.reprovarPorFalta(notaDefinitiva,frequencia);
        }

        return ResultadoConclusaoMatricula.reprovarPorDesempenho(
                realizouProvaFinal ? CriterioConclusaoMatricula.PROVA_FINAL : CriterioConclusaoMatricula.MEDIA, notaDefinitiva, frequencia);
    }
}