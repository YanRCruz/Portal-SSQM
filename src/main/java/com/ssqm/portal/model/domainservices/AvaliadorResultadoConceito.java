package com.ssqm.portal.model.domainservices;

import java.math.BigDecimal;

import com.ssqm.portal.model.entities.RegrasInstitucionais;
import com.ssqm.portal.model.enums.CriterioConclusaoMatricula;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.valueobjects.NotaConceito;
import com.ssqm.portal.model.valueobjects.Percentual;
import com.ssqm.portal.model.valueobjects.ResultadoConclusaoMatricula;

public class AvaliadorResultadoConceito implements AvaliadorResultadoFinal {

    @Override
    public ResultadoConclusaoMatricula avaliar(
            Nota notaDefinitiva,
            Percentual frequencia,
            boolean realizouProvaFinal,
            RegrasInstitucionais regras) {

        if (!(notaDefinitiva instanceof NotaConceito)) {
            throw new IllegalArgumentException("A nota deve ser um conceito.");
        }

        if (frequencia == null || regras == null) {
            throw new IllegalArgumentException("Os dados da avaliação não podem ser nulos.");
        }

        NotaConceito notaConceito = (NotaConceito) notaDefinitiva;
        BigDecimal notaNumerica = regras.getConversaoNota().paraNumerico(notaConceito.conceito());

        boolean frequenciaMinima = frequencia.isMaiorOuIgualA(regras.getFrequenciaMinima());
        BigDecimal minimaNumerica = realizouProvaFinal ? regras.getMediaMinimaFinal() : regras.getMediaAprovacaoDireta();

        boolean notaMinimaNumerica = notaNumerica.compareTo(minimaNumerica) >= 0;
        boolean notaMinimaConceito = realizouProvaFinal
                ? notaConceito.conceito().isSuperiorOuIgualA(regras.getConceitoMinimoFinal())
                : notaConceito.conceito().isSuperiorOuIgualA(regras.getConceitoAprovacaoDireta());

        boolean desempenhoMinimo = notaMinimaNumerica && notaMinimaConceito;
        CriterioConclusaoMatricula criterio = realizouProvaFinal ? CriterioConclusaoMatricula.PROVA_FINAL : CriterioConclusaoMatricula.MEDIA;

        if (frequenciaMinima && desempenhoMinimo) {
            return ResultadoConclusaoMatricula.aprovar(criterio, notaDefinitiva, frequencia);
        }

        if (!frequenciaMinima && !desempenhoMinimo) {
            return ResultadoConclusaoMatricula.reprovarPorDesempenhoEFalta(notaDefinitiva, frequencia);
        }

        if (!frequenciaMinima) {
            return ResultadoConclusaoMatricula.reprovarPorFalta(notaDefinitiva, frequencia);
        }

        return ResultadoConclusaoMatricula.reprovarPorDesempenho(criterio, notaDefinitiva, frequencia);
    }
}