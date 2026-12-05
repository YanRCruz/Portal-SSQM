package com.ssqm.portal.dao.mappers;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.LinkedHashSet;
import java.util.Set;

import com.ssqm.portal.model.entities.AproveitamentoEstudos;
import com.ssqm.portal.model.enums.Conceito;
import com.ssqm.portal.model.enums.StatusAproveitamento;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.interfaces.OrigemAproveitamento;
import com.ssqm.portal.model.valueobjects.NotaConceito;
import com.ssqm.portal.model.valueobjects.NotaNumerica;
import com.ssqm.portal.model.valueobjects.OrigemExterna;
import com.ssqm.portal.model.valueobjects.OrigemInterna;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;
import com.ssqm.portal.util.CsvUtils;

public class AproveitamentoEstudosMapper implements CsvMapper<AproveitamentoEstudos> {

    public static final String[] CABECALHO = {
        "ID", "ATIVO", "DISCENTE_ID", "MATRIZ_ID", "DISCIPLINA_ALVO_ID",
        "ORIGEM_TIPO", "ORIGEM_DADOS", "STATUS", "CARGA_HORARIA",
        "NOTA_TIPO", "NOTA_VALOR", "PERIODO_DEFERIMENTO", "PARECER"
    };

    @Override
    public String[] paraColunas(AproveitamentoEstudos aproveitamento) {
        String tipoOrigem;
        String dadosOrigem;
        OrigemAproveitamento origem = aproveitamento.getOrigem();

        if (origem instanceof OrigemInterna) {
            tipoOrigem = "INTERNA";
            Set<String> ids = ((OrigemInterna) origem).disciplinasSubstitutivasIds();
            dadosOrigem = CsvUtils.juntarCamposInternos(ids.toArray(new String[0]));
        } else if (origem instanceof OrigemExterna) {
            tipoOrigem = "EXTERNA";
            OrigemExterna externa = (OrigemExterna) origem;
            dadosOrigem = CsvUtils.juntarCamposInternos(
                new String[] {externa.nomeDisciplina(), externa.instituicaoExterna()}
            );
        } else {
            throw new IllegalArgumentException("Origem de aproveitamento não suportada.");
        }

        String tipoNota = "";
        String valorNota = "";
        if (aproveitamento.getNotaEquivalente().isPresent()) {
            Nota nota = aproveitamento.getNotaEquivalente().get();
            if (nota instanceof NotaNumerica) {
                tipoNota = "NUMERICA";
                valorNota = ((NotaNumerica) nota).valor().toPlainString();
            } else if (nota instanceof NotaConceito) {
                tipoNota = "CONCEITO";
                valorNota = ((NotaConceito) nota).conceito().name();
            }
        }

        String periodo = "";
        if (aproveitamento.getPeriodoDeferimento().isPresent()) {
            PeriodoLetivo p = aproveitamento.getPeriodoDeferimento().get();
            periodo = p.getAno() + "-" + p.getSemestre().getCodigo();
        }

        return new String[] {
            aproveitamento.getId(),
            Boolean.toString(aproveitamento.isAtivo()),
            aproveitamento.getDiscenteId(),
            aproveitamento.getMatrizId(),
            aproveitamento.getDisciplinaAlvoId(),
            tipoOrigem,
            dadosOrigem,
            aproveitamento.getStatus().name(),
            aproveitamento.getCargaHorariaAproveitada().toString(),
            tipoNota,
            valorNota,
            periodo,
            aproveitamento.getParecer()
        };
    }

    @Override
    public AproveitamentoEstudos deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de aproveitamento inválido.");
        }

        OrigemAproveitamento origem;
        String[] dadosOrigem = CsvUtils.separarCamposInternos(colunas[6]);
        if ("INTERNA".equals(colunas[5])) {
            Set<String> ids = new LinkedHashSet<>();
            for (String id : dadosOrigem) {
                if (!id.isEmpty()) {
                    ids.add(id);
                }
            }
            origem = new OrigemInterna(ids);
        } else if ("EXTERNA".equals(colunas[5])) {
            if (dadosOrigem.length != 2) {
                throw new IllegalArgumentException("Dados da origem externa inválidos.");
            }
            origem = new OrigemExterna(dadosOrigem[0], dadosOrigem[1]);
        } else {
            throw new IllegalArgumentException("Tipo de origem de aproveitamento inválido.");
        }

        Nota nota = null;
        if (!colunas[9].isEmpty() || !colunas[10].isEmpty()) {
            if (colunas[9].isEmpty() || colunas[10].isEmpty()) {
                throw new IllegalArgumentException("Os dados da nota devem ser informados juntos.");
            }
            if ("NUMERICA".equals(colunas[9])) {
                nota = new NotaNumerica(new BigDecimal(colunas[10]));
            } else if ("CONCEITO".equals(colunas[9])) {
                nota = new NotaConceito(Conceito.valueOf(colunas[10]));
            } else {
                throw new IllegalArgumentException("Tipo de nota inválido.");
            }
        }

        PeriodoLetivo periodo = null;
        if (!colunas[11].isEmpty()) {
            periodo = PeriodoLetivo.parsePeriodo(colunas[11]);
        }

        return AproveitamentoEstudos.recriar(
            colunas[0],
            Boolean.parseBoolean(colunas[1]),
            colunas[2],
            colunas[3],
            colunas[4],
            origem,
            StatusAproveitamento.valueOf(colunas[7]),
            Duration.parse(colunas[8]),
            nota,
            periodo,
            colunas[12]
        );
    }
}
