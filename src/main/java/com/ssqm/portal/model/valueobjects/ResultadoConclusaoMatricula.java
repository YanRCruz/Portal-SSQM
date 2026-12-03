package com.ssqm.portal.model.valueobjects;

import java.util.Objects;

import com.ssqm.portal.model.enums.CriterioConclusaoMatricula;
import com.ssqm.portal.model.enums.DesfechoMatricula;

public record ResultadoConclusaoMatricula(DesfechoMatricula desfecho, CriterioConclusaoMatricula criterio,Nota notaFinal,Percentual frequenciaFinal) {

    public ResultadoConclusaoMatricula {
        Objects.requireNonNull(desfecho, "O desfecho não pode ser nulo.");
        Objects.requireNonNull(criterio, "O critério não pode ser nulo.");
        Objects.requireNonNull(notaFinal, "A nota final não pode ser nula.");
        Objects.requireNonNull(frequenciaFinal, "A frequência final não pode ser nula.");
    }

    public static ResultadoConclusaoMatricula aprovar(CriterioConclusaoMatricula criterio,Nota notaFinal,Percentual frequenciaFinal) {
        return new ResultadoConclusaoMatricula(DesfechoMatricula.APROVADO, criterio, notaFinal, frequenciaFinal);
    }

    public static ResultadoConclusaoMatricula reprovarPorDesempenho(CriterioConclusaoMatricula criterio, Nota notaFinal,Percentual frequenciaFinal) {
        return new ResultadoConclusaoMatricula(DesfechoMatricula.REPROVADO, criterio, notaFinal, frequenciaFinal);
    }

    public static ResultadoConclusaoMatricula reprovarPorFalta(Nota notaFinal,Percentual frequenciaFinal) {
        return new ResultadoConclusaoMatricula(DesfechoMatricula.REPROVADO, CriterioConclusaoMatricula.FALTA, notaFinal, frequenciaFinal);
    }

    public static ResultadoConclusaoMatricula reprovarPorDesempenhoEFalta(Nota notaFinal, Percentual frequenciaFinal) {
        return new ResultadoConclusaoMatricula(DesfechoMatricula.REPROVADO, CriterioConclusaoMatricula.DESEMPENHO_E_FALTA, notaFinal, frequenciaFinal);
    }

    public static ResultadoConclusaoMatricula recriar(DesfechoMatricula desfecho, CriterioConclusaoMatricula criterio, Nota notaFinal,Percentual frequenciaFinal) {
        return new ResultadoConclusaoMatricula(desfecho, criterio, notaFinal, frequenciaFinal);
    }

    public DesfechoMatricula getDesfecho() {
        return desfecho;
    }

    public CriterioConclusaoMatricula getCriterio() {
        return criterio;
    }

    public Nota getNotaFinal() {
        return notaFinal;
    }

    public Percentual getFrequenciaFinal() {
        return frequenciaFinal;
    }
}
