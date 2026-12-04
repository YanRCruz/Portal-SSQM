package com.ssqm.portal.dao.mappers;

import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

import com.ssqm.portal.model.entities.Turma;
import com.ssqm.portal.model.enums.DiaSemana;
import com.ssqm.portal.model.enums.RegraRecuperacao;
import com.ssqm.portal.model.enums.StatusTurma;
import com.ssqm.portal.model.enums.TipoTurma;
import com.ssqm.portal.model.valueobjects.BlocoHorario;
import com.ssqm.portal.model.valueobjects.HorarioAula;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;
import com.ssqm.portal.util.CsvUtils;

public class TurmaMapper implements CsvMapper<Turma> {

    public static final String[] CABECALHO = {
        "ID",
        "TIPO",
        "TURMA_PAI_ID",
        "CODIGO",
        "DISCIPLINA_ID",
        "PERIODO",
        "DOCENTES",
        "VAGAS_DISPONIVEIS",
        "VAGAS_TOTAIS",
        "HORARIOS",
        "STATUS",
        "REGRA_RECUPERACAO"
    };

    @Override
    public String[] paraColunas(Turma turma) {
        String[] docentes = turma.getDocentesId().toArray(new String[0]);
        String docentesTexto = CsvUtils.juntarCamposInternos(docentes);

        String[] horarios = new String[turma.getHorarios().size()];
        int indice = 0;

        for (HorarioAula horario : turma.getHorarios()) {
            BlocoHorario bloco = horario.getBlocoHorario();
            String[] dados = {
                horario.getDiaSemana().name(),
                bloco.codigo(),
                bloco.inicio().toString(),
                bloco.fim().toString(),
                Integer.toString(bloco.qteAulas())
            };
            horarios[indice] = CsvUtils.juntarCamposInternos(dados);
            indice++;
        }

        String regra = "";
        if (turma.getRegraRecuperacao().isPresent()) {
            regra = turma.getRegraRecuperacao().get().name();
        }

        return new String[] {
            turma.getId(),
            turma.getTipoTurma().name(),
            turma.getTurmaPaiId().orElse(""),
            turma.getCodigo(),
            turma.getDisciplinaId(),
            formatarPeriodo(turma.getPeriodo()),
            docentesTexto,
            Integer.toString(turma.getVagasDisponiveis()),
            Integer.toString(turma.getVagasTotais()),
            CsvUtils.juntarCamposInternos(horarios),
            turma.getStatus().name(),
            regra
        };
    }

    @Override
    public Turma deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de turma inválido.");
        }

        Set<String> docentes = new HashSet<>();
        String[] listaDocentes = CsvUtils.separarCamposInternos(colunas[6]);
        for (String docente : listaDocentes) {
            if (!docente.isEmpty()) {
                docentes.add(docente);
            }
        }

        Set<HorarioAula> horarios = new HashSet<>();
        String[] listaHorarios = CsvUtils.separarCamposInternos(colunas[9]);
        for (String registro : listaHorarios) {
            if (registro.isEmpty()) {
                continue;
            }

            String[] dados = CsvUtils.separarCamposInternos(registro);
            if (dados.length != 5) {
                throw new IllegalArgumentException("Horário da turma inválido.");
            }

            BlocoHorario bloco = new BlocoHorario(
                dados[1],
                LocalTime.parse(dados[2]),
                LocalTime.parse(dados[3]),
                Integer.parseInt(dados[4])
            );
            horarios.add(new HorarioAula(bloco, DiaSemana.valueOf(dados[0])));
        }

        RegraRecuperacao regra = null;
        if (!colunas[11].isEmpty()) {
            regra = RegraRecuperacao.valueOf(colunas[11]);
        }

        String turmaPaiId = colunas[2].isEmpty() ? null : colunas[2];

        return Turma.recriar(
            colunas[0],
            turmaPaiId,
            StatusTurma.valueOf(colunas[10]),
            Integer.parseInt(colunas[7]),
            docentes,
            horarios,
            regra,
            TipoTurma.valueOf(colunas[1]),
            colunas[3],
            colunas[4],
            PeriodoLetivo.parsePeriodo(colunas[5]),
            Integer.parseInt(colunas[8])
        );
    }

    private String formatarPeriodo(PeriodoLetivo periodo) {
        return periodo.getAno() + "-" + periodo.getSemestre().getCodigo();
    }
}