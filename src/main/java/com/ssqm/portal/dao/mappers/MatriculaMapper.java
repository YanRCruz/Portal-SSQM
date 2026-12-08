package com.ssqm.portal.dao.mappers;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

import com.ssqm.portal.model.entities.MatriculaTurma;
import com.ssqm.portal.model.enums.Conceito;
import com.ssqm.portal.model.enums.CriterioConclusaoMatricula;
import com.ssqm.portal.model.enums.DesfechoMatricula;
import com.ssqm.portal.model.enums.SituacaoMatriculaTurma;
import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.valueobjects.NotaConceito;
import com.ssqm.portal.model.valueobjects.NotaNumerica;
import com.ssqm.portal.model.valueobjects.Percentual;
import com.ssqm.portal.model.valueobjects.ResultadoConclusaoMatricula;
import com.ssqm.portal.util.CsvUtils;

public class MatriculaMapper implements CsvMapper<MatriculaTurma> {

    public static final String[] CABECALHO = {
        "ID",
        "SITUACAO",
        "DISCENTE_ID",
        "TURMA_ID",
        "SUBTURMA_ID",
        "SISTEMA_AVALIACAO",
        "NOTAS",
        "RESULTADO_DESFECHO",
        "RESULTADO_CRITERIO",
        "RESULTADO_NOTA_TIPO",
        "RESULTADO_NOTA_VALOR",
        "RESULTADO_FREQUENCIA"
    };

    @Override
    public String[] paraColunas(MatriculaTurma matricula) {
        String[] notas = new String[matricula.getNotas().size() * 3];
        int indice = 0;

        for (Map.Entry<String, Nota> entrada : matricula.getNotas().entrySet()) {
            notas[indice] = entrada.getKey();
            notas[indice + 1] = tipoNota(entrada.getValue());
            notas[indice + 2] = valorNota(entrada.getValue());
            indice = indice + 3;
        }

        ResultadoConclusaoMatricula resultado = matricula.getResultado().orElse(null);
        Nota notaFinal = null;
        if (resultado != null) {
            notaFinal = resultado.notaFinal();
        }

        String desfecho = "";
        String criterio = "";
        String tipo = "";
        String valor = "";
        String frequencia = "";

        if (resultado != null) {
            desfecho = resultado.desfecho().name();
            criterio = resultado.criterio().name();
            tipo = tipoNota(notaFinal);
            valor = valorNota(notaFinal);
            frequencia = resultado.frequenciaFinal().valor().toPlainString();
        }

        return new String[] {
            matricula.getId(),
            matricula.getSituacao().name(),
            matricula.getDiscenteId(),
            matricula.getTurmaId(),
            matricula.getSubTurmaId().orElse(""),
            matricula.getTipoSistemaAvaliacao().name(),
            CsvUtils.juntarCamposInternos(notas),
            desfecho,
            criterio,
            tipo,
            valor,
            frequencia
        };
    }

    @Override
    public MatriculaTurma deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de matrícula inválido.");
        }

        String[] dadosNotas = CsvUtils.separarCamposInternos(colunas[6]);
        if (dadosNotas.length % 3 != 0) {
            throw new IllegalArgumentException("Lista de notas inválida.");
        }

        Map<String, Nota> notas = new LinkedHashMap<>();
        for (int i = 0; i < dadosNotas.length; i = i + 3) {
            notas.put(dadosNotas[i], lerNota(dadosNotas[i + 1], dadosNotas[i + 2]));
        }

        ResultadoConclusaoMatricula resultado = null;
        boolean temResultado = false;
        for (int i = 7; i < 12; i++) {
            if (!colunas[i].isEmpty()) {
                temResultado = true;
            }
        }

        if (temResultado) {
            for (int i = 7; i < 12; i++) {
                if (colunas[i].isEmpty()) {
                    throw new IllegalArgumentException(
                        "Os campos do resultado da matrícula devem ser preenchidos em conjunto."
                    );
                }
            }
            resultado = ResultadoConclusaoMatricula.recriar(
                DesfechoMatricula.valueOf(colunas[7]),
                CriterioConclusaoMatricula.valueOf(colunas[8]),
                lerNota(colunas[9], colunas[10]),
                new Percentual(new BigDecimal(colunas[11]))
            );
        }

        String subturmaId = colunas[4].isEmpty() ? null : colunas[4];

        return MatriculaTurma.recriar(
            colunas[0],
            SituacaoMatriculaTurma.valueOf(colunas[1]),
            notas,
            resultado,
            colunas[2],
            colunas[3],
            subturmaId,
            TipoSistemaAvaliacao.valueOf(colunas[5])
        );
    }

    private String tipoNota(Nota nota) {
        if (nota instanceof NotaNumerica) {
            return "NUMERICA";
        }
        if (nota instanceof NotaConceito) {
            return "CONCEITO";
        }
        throw new IllegalArgumentException("Tipo de nota não suportado.");
    }

    private String valorNota(Nota nota) {
        if (nota instanceof NotaNumerica) {
            return ((NotaNumerica) nota).valor().toPlainString();
        }
        if (nota instanceof NotaConceito) {
            return ((NotaConceito) nota).conceito().name();
        }
        throw new IllegalArgumentException("Nota não suportada.");
    }

    private Nota lerNota(String tipo, String valor) {
        if ("NUMERICA".equals(tipo)) {
            return new NotaNumerica(new BigDecimal(valor));
        }
        if ("CONCEITO".equals(tipo)) {
            return new NotaConceito(Conceito.valueOf(valor));
        }
        throw new IllegalArgumentException("Tipo de nota inválido: " + tipo);
    }
}